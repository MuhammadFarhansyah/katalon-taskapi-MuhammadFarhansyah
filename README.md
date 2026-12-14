# Katalon API Automation - FakeRestAPI

Proyek pengujian API Automation menggunakan **Katalon Studio** terhadap public API **FakeRestAPI** (`https://fakerestapi.azurewebsites.net/api/v1`) pada kategori **Activities** (`GET`, `POST`, `PUT`, `DELETE`).

## Target API & Skenario Pengujian
- **Base URL**: `https://fakerestapi.azurewebsites.net/api/v1`
- **Kategori / Endpoint**: `Activities` (`/api/v1/Activities`)
- **Skenario Test Case**:
  1. **TC01_GET_All_Activities (`GET`)**: Mengambil seluruh daftar data activity dan memverifikasi HTTP status `200` serta isi response tidak kosong.
  2. **TC02_GET_Activity_By_Id (`GET`)**: Mengambil detail data activity berdasarkan ID tertentu dan memverifikasi HTTP status `200` serta nilai `id`.
  3. **TC03_POST_Create_Activity (`POST`)**: Mengirim payload JSON activity baru dengan header/media type JSON dan memverifikasi HTTP status `200` serta kesesuaian field `title`.
  4. **TC04_PUT_Update_Activity (`PUT`)**: Mengirim payload JSON pembaruan activity berdasarkan ID dan memverifikasi HTTP status `200` serta data yang diperbarui.
  5. **TC05_DELETE_Activity (`DELETE`)**: Mengirim request penghapusan activity berdasarkan ID dan memverifikasi HTTP status `200`.

## Struktur Proyek & Test Suite
- **Object Repository (`Activities`)**: `GET_All_Activities`, `GET_Activity_By_Id`, `POST_Create_Activity`, `PUT_Update_Activity`, `DELETE_Activity`.
- **Test Cases**: `TC01_GET_All_Activities`, `TC02_GET_Activity_By_Id`, `TC03_POST_Create_Activity`, `TC04_PUT_Update_Activity`, `TC05_DELETE_Activity`.
- **Test Suite**: `TS_FakeRestAPI_Activities` (menjalankan seluruh test case secara berurutan).

## Urutan Pembuatan & Cara Menjalankan
1. Membuat request pada `Object Repository/Activities` untuk method `GET`, `POST`, `PUT`, dan `DELETE`, serta memastikan header/media type JSON dan body `POST`/`PUT` terkonfigurasi dengan benar.
2. Membuat Test Case (`TC01`–`TC05`) untuk mengirim request dan memvalidasi HTTP status code serta field pada response.
3. Menggabungkan seluruh Test Case ke dalam Test Suite `TS_FakeRestAPI_Activities`.
4. Buka proyek di **Katalon Studio**, masuk ke **Test Suites > TS_FakeRestAPI_Activities**, lalu klik **Run** dan pantau hasilnya di **Log Viewer** / **Console**.

## Hasil Pengujian & Catatan
- Seluruh skenario pada `TS_FakeRestAPI_Activities` berjalan dengan hasil **Passed** (HTTP status `200` pada tiap request).
- Karena FakeRestAPI bersifat *mock/stateless* untuk operasi tulis/hapus, request `POST`, `PUT`, dan `DELETE` mengembalikan status `200` dan payload simulasi tanpa mengubah data secara permanen di database publik.

## Video Penjelasan & Demo
- Link video penjelasan skenario, urutan pembuatan, dan hasil pengujian: `https://drive.google.com/file/d/1VqMx-BXKfV91E991IXSEQLqc0oKszAPn/view?usp=sharing`
