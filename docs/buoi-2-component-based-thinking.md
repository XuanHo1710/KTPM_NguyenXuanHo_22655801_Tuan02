# Buoi 2 - Component-Based Thinking (Course Management)

Muc tieu: Demo cach chia module theo 2 huong de thay duoc su khac nhau trong tu duy kien truc.

## 1) Domain Decomposition (chia theo nghiep vu)

```mermaid
flowchart TB
  UI[Web UI]

  subgraph DomainModules[Domain Modules]
    Student[Student Module]
    Instructor[Instructor Module]
    Course[Course Module]
    Enrollment[Enrollment Module]
    Payment[Payment Module]
    Report[Reporting Module]
  end

  DB[(Database)]

  UI --> Student
  UI --> Instructor
  UI --> Course
  UI --> Enrollment
  UI --> Payment
  UI --> Report

  Student --> DB
  Instructor --> DB
  Course --> DB
  Enrollment --> DB
  Payment --> DB
  Report --> DB

  Enrollment --> Course
  Enrollment --> Student
  Course --> Instructor
  Payment --> Enrollment
  Report --> Enrollment
  Report --> Course
```

Nhan xet nhanh:

- Moi module dai dien cho 1 domain concept ro rang.
- Rule nghiep vu nam gan nhau, de doi voi team theo domain.
- Boundary nghiep vu ro hon, de mo rong sau nay.

## 2) Technical Partitioning (chia theo ky thuat)

```mermaid
flowchart TB
  UI[Web UI]

  subgraph TechnicalLayers[Technical Layers]
    Controller[Controller Layer]
    Service[Service Layer]
    Repository[Repository Layer]
    Entity[Entity Layer]
    DTO[DTO Mapper Layer]
    Security[Security Config]
  end

  DB[(Database)]

  UI --> Controller
  Controller --> DTO
  Controller --> Service
  Service --> Repository
  Service --> Entity
  Service --> Security
  Repository --> DB
```

Nhan xet nhanh:

- Cac module gom theo loai ky thuat (controller/service/repository).
- De bat dau nhanh voi app nho, cau truc quen thuoc voi Spring.
- Nhung logic cua 1 domain thuong bi tach ra nhieu folder.

## 3) Vi sao 2 cach cho ket qua khac nhau?

- Domain decomposition tra loi cau hoi: "He thong co nhung nghiep vu nao?"
- Technical partitioning tra loi cau hoi: "He thong duoc xay dung bang nhung tang ky thuat nao?"
- Khac nhau o goc nhin:
  - Domain: uu tien business capability va boundary nghiep vu.
  - Technical: uu tien code organization theo framework/layer.
- Vi du cung la chuc nang dang ky khoa hoc:
  - Domain view: nam trong Enrollment module.
  - Technical view: nam rai o controller + service + repository + entity.

## 4) Quyet dinh chon huong cho bai nay

Chon: Domain Decomposition (muc don gian).

Ly do:

- De thuyet trinh kien truc: nguoi nghe thay ngay he thong co cac phan nghiep vu gi.
- De mo rong trong cac buoi sau (them exam, certificate, notification) ma khong pha vo structure chinh.
- Dung cho bai tap nho van gon: moi domain co the giu 3 lop nho ben trong (controller/service/repository) neu can.

## 5) Deliverable tom tat

- Da co 2 module diagram:
  - Domain Decomposition.
  - Technical Partitioning.
- Da co ly do tai sao ket qua khac nhau.
- Da chot 1 huong de lam tiep: Domain Decomposition.
