# TrueShade Project Handoff

## Project Overview

TrueShade is a Spring Boot backend for a pluggable beauty ecommerce review module. It is not a complete ecommerce platform. The authentication and login flow are assumed to be handled by the host ecommerce service.

TrueShade focuses on making lipstick reviews more useful for informed purchase decisions. A shopper should be able to select a specific brand, product, and shade, then read reviews from people with relevant profile context such as skin tone, undertone, lip pigmentation, and lip type.

The current product focus is lipstick, but the review system is designed so it can later be adapted to other ecommerce products or beauty categories.

## Core Idea

The review is not for a brand in general and not for a generic product line alone. The review is for the exact purchasable item/variant:

```text
Brand -> Product -> Shade
```

Example:

```text
Maybelline -> SuperStay Matte Ink Liquid Lipstick -> 80 Ruler
```

In the current backend, the `Review` points to `shadeId`. Since each `Shade` belongs to a `Product`, and each `Product` belongs to a `Brand`, this gives the exact item being reviewed.

This is intentional. Each shade of a lipstick product has its own `shade_id`, and reviews are attached to that shade.

## Technology Stack

- Java 21
- Spring Boot 3.4.1
- Maven
- Spring Web
- Spring Data JPA
- PostgreSQL
- Lombok
- Bean Validation
- springdoc-openapi Swagger UI

## Current Backend Domain Model

### Brand

Fields:
- `id`
- `name`
- `description`
- `createdAt`
- `updatedAt`

Relationship:
- One brand has many products.

### Product

Fields:
- `id`
- `name`
- `category`
- `description`
- `brand`
- `createdAt`
- `updatedAt`

Relationship:
- Many products belong to one brand.
- One product has many shades.

### Shade

Fields:
- `id`
- `name`
- `hexCode`
- `description`
- `product`
- `createdAt`
- `updatedAt`

Relationship:
- Many shades belong to one product.
- One shade has many reviews.

Important note:
`Shade` currently represents the specific reviewable variant. Later, it could be renamed conceptually to `ProductShade` or `ProductVariant`, but the current model is valid.

### User

Fields:
- `id`
- `name`
- `email`
- `skinTone`
- `undertone`
- `lipPigmentation`
- `lipType`
- `createdAt`
- `updatedAt`

Relationship:
- One user has many reviews.

Authentication note:
TrueShade does not currently implement authentication. The user is identified by email because the host ecommerce platform is expected to handle login and identity.

### Review

Fields:
- `id`
- `user`
- `shade`
- `pros`
- `cons`
- `additionalThoughts`
- `bestSuitedFor`
- `answers`
- `images`
- `createdAt`
- `updatedAt`

Relationship:
- Many reviews belong to one user.
- Many reviews belong to one shade.
- One review has many answers.
- One review has many images.

### Question

Fields:
- `id`
- `questionText`
- `questionType`
- `createdAt`
- `updatedAt`

Expected question types:
- `RATING`
- `YES_NO`
- `BOOLEAN`
- `TEXT`

### Answer

Fields:
- `id`
- `review`
- `question`
- `answerValue`
- `createdAt`
- `updatedAt`

### ReviewImage

Fields:
- `id`
- `imageUrl`
- `imageType`
- `review`
- `createdAt`
- `updatedAt`

Current image strategy:
Images are stored as URLs. Real file upload is not implemented yet.

## Current DTOs

### Request DTOs

- `BrandRequestDto`
- `ProductRequestDto`
- `ShadeRequestDto`
- `UserRequestDto`
- `QuestionRequestDto`
- `ReviewRequestDto`
  - nested `AnswerRequestDto`
  - nested `ReviewImageRequestDto`

### Response DTOs

- `BrandResponseDto`
- `ProductResponseDto`
- `ShadeResponseDto`
- `UserResponseDto`
- `QuestionResponseDto`
- `ReviewResponseDto`

## Important Review Response Shape

`ReviewResponseDto` currently includes:

- review id
- user id
- user name
- user skin tone
- user undertone
- user lip pigmentation
- user lip type
- brand id
- brand name
- product id
- product name
- shade id
- shade name
- pros
- cons
- additional thoughts
- best suited for
- created time
- structured answers
- image URLs

This is important because shoppers should be able to judge reviews based on the reviewer profile.

## Current Backend Endpoints

### Brand Endpoints

```text
POST /api/brands
GET /api/brands
GET /api/brands?query=...
GET /api/brands/{id}
```

### Product Endpoints

```text
POST /api/products
GET /api/products
GET /api/products?query=...
GET /api/products?brandId=...
GET /api/products/{id}
PUT /api/products/{id}
DELETE /api/products/{id}
GET /api/products/{id}/shades
```

### Shade Endpoints

```text
POST /api/shades
GET /api/shades
GET /api/shades?query=...
GET /api/shades?productId=...
GET /api/shades/{id}
PUT /api/shades/{id}
DELETE /api/shades/{id}
GET /api/shades/{id}/reviews
```

### User Endpoints

```text
POST /api/users
POST /api/users/resolve
GET /api/users
GET /api/users/{id}
GET /api/users/by-email?email=...
```

`POST /api/users/resolve` should find an existing user by email or create a new user if one does not exist.

### Question Endpoints

```text
POST /api/questions
GET /api/questions
GET /api/questions/{id}
PUT /api/questions/{id}
DELETE /api/questions/{id}
```

### Review Endpoints

```text
POST /api/reviews
GET /api/reviews/{id}
GET /api/reviews?shadeId=...
GET /api/reviews?productId=...
GET /api/reviews?userId=...
```

## Verified Backend Flow

The backend was compiled and tested successfully with Maven using JDK 21.

The following live HTTP flow was also tested successfully:

```text
create brand
search brand
create product
search product
filter product by brand
create shade
list product shades
filter shades by product
search shades
resolve user
get user by email
create question
submit review
get review by id
get reviews by shade
get reviews by product
get reviews by user
```

All tested endpoints returned the expected status codes.

## Current Environment Notes

The backend runs on:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

The project targets Java 21. On the current machine, Maven needs to be run with:

```bash
JAVA_HOME=/Users/pragatitripathi/Library/Java/JavaVirtualMachines/temurin-21.0.11/Contents/Home ./mvnw test
```

Current database configuration is in `src/main/resources/application.properties`:

```text
spring.datasource.url=jdbc:postgresql://localhost:5432/trueshade_db
spring.datasource.username=pragatitripathi
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

Important note:
The project currently uses the local PostgreSQL database for development and tests. Live endpoint checks inserted sample data into the local database.

## Current Backend Concerns

These are not blockers for the frontend, but should be improved later:

- No separate test profile yet.
- No seed data strategy yet.
- `ddl-auto=update` is useful during development but should be replaced with migrations later.
- CORS configuration may be needed before Angular can call the API from `localhost:4200`.
- Authentication is intentionally out of scope for now.
- Real image upload is not implemented.
- Review analytics are not implemented yet.
- Default lipstick review questions are not seeded yet.

## Recommended Next Step

Build the Angular frontend for the complete user flow.

## Angular Frontend Requirements

The frontend should use Angular and communicate with the backend on:

```text
http://localhost:8080
```

Angular will likely run on:

```text
http://localhost:4200
```

### Route Plan

Recommended routes:

```text
/entry
/dashboard
/products/:productId
/shades/:shadeId/reviews
```

### Page 1: User Entry

Purpose:
Simulate ecommerce identity handoff.

Fields:
- name
- email
- skin tone
- undertone
- lip pigmentation
- lip type

Behavior:
- Submit to `POST /api/users/resolve`
- Store the returned user in frontend state or local storage.
- Redirect to dashboard.

### Page 2: Dashboard / Search

Purpose:
Let user find the lipstick item they want to review or inspect.

Required behavior:
- Search brands using `GET /api/brands?query=...`
- Search products using `GET /api/products?query=...`
- Support brand-first browsing:
  - user selects brand
  - frontend calls `GET /api/products?brandId=...`

Product cards should show:
- product name
- brand name
- category
- description

### Page 3: Product Detail

Purpose:
Show product and its available shades.

Required behavior:
- Fetch product by `GET /api/products/{id}`
- Fetch shades by `GET /api/products/{id}/shades`
- Display shade cards.

Shade card should show:
- shade name
- hex color swatch
- description

Clicking a shade should navigate to:

```text
/shades/:shadeId/reviews
```

### Page 4: Shade Reviews

Purpose:
Show reviews for the exact product shade.

Required behavior:
- Fetch shade by `GET /api/shades/{id}`
- Fetch reviews by `GET /api/shades/{id}/reviews`
- Display the exact review target:

```text
Brand -> Product -> Shade
```

Each review card should show:
- reviewer name
- skin tone
- undertone
- lip pigmentation
- lip type
- pros
- cons
- best suited for
- additional thoughts
- structured answers
- images, if present

### Review Form

Purpose:
Let current user submit a review for the selected shade.

Required behavior:
- Use current user id from session/local storage.
- Use selected shade id from route.
- Fetch questions from `GET /api/questions`.
- Render fields based on `questionType`.

Suggested rendering:

```text
RATING -> numeric rating or radio options
YES_NO -> yes/no select or radio options
BOOLEAN -> yes/no select or radio options
TEXT -> text input or textarea
```

Additional review fields:
- pros
- cons
- additional thoughts
- best suited for
- optional image URL
- optional image type

Submit payload to:

```text
POST /api/reviews
```

After successful submission:
- refresh `GET /api/shades/{shadeId}/reviews`
- show the newly submitted review in the list

## Recommended Angular File Structure

```text
src/app/models/
  brand.model.ts
  product.model.ts
  shade.model.ts
  user.model.ts
  question.model.ts
  review.model.ts

src/app/services/
  brand.service.ts
  product.service.ts
  shade.service.ts
  user.service.ts
  question.service.ts
  review.service.ts
  session.service.ts

src/app/pages/
  user-entry/
  dashboard/
  product-detail/
  shade-reviews/

src/app/components/
  product-card/
  shade-card/
  review-card/
  review-form/
  user-context-chip/
```

## Angular Model Expectations

The Angular interfaces should match the backend DTOs.

Important models:

```typescript
export interface UserResponse {
  id: number;
  name: string;
  email: string;
  skinTone?: string;
  undertone?: string;
  lipPigmentation?: string;
  lipType?: string;
  createdAt?: string;
}
```

```typescript
export interface ProductResponse {
  id: number;
  name: string;
  category: string;
  description?: string;
  brandId: number;
  brandName: string;
}
```

```typescript
export interface ShadeResponse {
  id: number;
  name: string;
  hexCode?: string;
  description?: string;
  productId: number;
  productName: string;
  brandId: number;
  brandName: string;
}
```

```typescript
export interface ReviewResponse {
  id: number;
  userId: number;
  userName: string;
  userSkinTone?: string;
  userUndertone?: string;
  userLipPigmentation?: string;
  userLipType?: string;
  brandId: number;
  brandName: string;
  productId: number;
  productName: string;
  shadeId: number;
  shadeName: string;
  pros?: string;
  cons?: string;
  additionalThoughts?: string;
  bestSuitedFor?: string;
  createdAt?: string;
  answers: AnswerResponse[];
  images: ImageResponse[];
}
```

## Design Guidance

This should not be a marketing landing page. The first screen should be a usable app experience.

The UI should feel like a clean ecommerce review dashboard:
- clear
- practical
- easy to scan
- focused on product/shade decision-making

Important UI principle:
Reviewer context should be visible and easy to compare because that is the main value of TrueShade.

## Things To Add Before Or During Frontend Work

### CORS

If Angular cannot call the backend, add a Spring Boot CORS configuration allowing:

```text
http://localhost:4200
```

### Seed Questions

The app needs default lipstick review questions for a good demo.

Suggested questions:
- How pigmented is this shade?
- Does it oxidize after application?
- How comfortable is it on the lips?
- How long does it last?
- Is it transfer proof?
- Does it settle into lip lines?
- Would you repurchase it?
- How close is the shade to online product images?

### Future Review Analytics

Later, add analysis based on review data:
- average rating by shade
- most common pros/cons
- best suited skin tones
- comfort score
- longevity score
- pigmentation score

This is not required for the current frontend milestone.

## Immediate Goal

Build and verify the Angular frontend so the complete demo flow works:

```text
resolve user
search brand/product
select product
select shade
view existing reviews
submit structured review
see submitted review appear with reviewer context
```

