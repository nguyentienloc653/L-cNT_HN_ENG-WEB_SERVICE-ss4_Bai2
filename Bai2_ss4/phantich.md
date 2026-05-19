# Phan tich POST va PUT

## 1. So sanh POST va PUT

| Tieu chi | POST | PUT |
|---|---|---|
| Muc dich | Gui du lieu len server de server xu ly, thuong dung de tao moi tai nguyen. Server co the tu sinh id/URI cho tai nguyen moi. | Gui du lieu len server de tao moi hoac thay the toan bo tai nguyen tai mot URI da xac dinh. Client thuong biet truoc URI/id cua tai nguyen. |
| Idempotent | Khong idempotent. Gui cung mot request POST nhieu lan co the tao ra nhieu tai nguyen khac nhau hoac thuc hien hanh dong nhieu lan. | Idempotent. Gui cung mot request PUT nhieu lan thi trang thai cuoi cung cua tai nguyen van giong nhau. |
| Khi nao dung | Dung khi can tao tai nguyen moi ma id do server tu sinh, hoac khi can gui yeu cau xu ly nhu dang nhap, thanh toan, gui form. | Dung khi client muon cap nhat/thay the toan bo tai nguyen da ton tai, hoac tao tai nguyen tai URI cu the do client chi dinh. |

## 2. Phan tich tinh huong don hang

Yeu cau nghiep vu:

- API nhan thong tin don hang tu client.
- API tao moi don hang trong he thong.
- Moi don hang gom: `customerName`, `address`, `productId`, `quantity`.
- He thong tu sinh `orderId`.
- API nhan du lieu tu body cua request, khong phai query param.
- Server tra ve doi tuong `Order` hoan chinh, gom ca `orderId`.

Trong tinh huong nay, endpoint phu hop la:

```http
POST /api/v1/orders
Content-Type: application/json

{
  "customerName": "Nguyen Van A",
  "address": "Ha Noi",
  "productId": "P001",
  "quantity": 2
}
```

Ket qua server tra ve co the la:

```json
{
  "orderId": "O1001",
  "customerName": "Nguyen Van A",
  "address": "Ha Noi",
  "productId": "P001",
  "quantity": 2
}
```

## 3. Dong nghiep nao dung?

Dong nghiep B dung.

Ly do: API dang tao moi mot tai nguyen `Order`, trong khi `orderId` do he thong tu sinh. Client khong biet truoc `orderId`, nen client khong the gui request toi mot URI cu the nhu `/api/v1/orders/O1001`. Vi vay, client nen gui du lieu don hang vao body cua request `POST /api/v1/orders`, sau do server tao don hang moi va tra ve doi tuong `Order` day du.

Dong nghiep A noi "dung PUT vi chung ta dang dua du lieu len server" la chua chinh xac. Ca POST va PUT deu co the gui du lieu len server trong body request. Diem khac nhau quan trong la y nghia cua request:

- POST phu hop khi tao moi tai nguyen va server tu sinh id.
- PUT phu hop khi client ghi de hoac tao tai nguyen tai mot URI da biet truoc.

Neu dung `PUT /api/v1/orders` cho tinh huong nay thi khong phu hop, vi URI `/api/v1/orders` dai dien cho tap hop don hang, khong phai mot don hang cu the can thay the. PUT thuong se hop ly hon neu client da biet id, vi du:

```http
PUT /api/v1/orders/O1001
Content-Type: application/json

{
  "customerName": "Nguyen Van A",
  "address": "Ha Noi",
  "productId": "P001",
  "quantity": 2
}
```

## 4. Ket luan

Voi bai toan tao moi don hang va server tu sinh `orderId`, nen dung:

```http
POST /api/v1/orders
```

Dong nghiep B dung vi day la thao tac tao moi tai nguyen trong collection `orders`, du lieu duoc gui trong body, va server chiu trach nhiem sinh `orderId`.
