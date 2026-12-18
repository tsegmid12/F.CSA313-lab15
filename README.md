# Лаб 15 — Git workflow, PR review ба CI

- **Оюутан:** Э.Цэгмид
- **Оюутны код:** B232270107
- **Ашигласан орчин:** Java 17.0.21.1 (Microsoft), Apache Maven 3.10.3, Windows 11
- **Хувилбарын бодит гаралт:** [`results/versions.txt`](results/versions.txt)

## Зорилго ба CI

Энэ Maven төсөл нь `Calculator`-ийн арифметик үйлдлүүдийг тестэлж, `main` branch дээр PR болон гурван CI хаалгыг ашиглана:

1. Checkstyle: `checkstyle.xml` дүрмүүд, тестийн эх кодыг хамруулна.
2. Surefire: JUnit 5 тестүүд.
3. JaCoCo: шугамын хамралт дор хаяж 80%.

GitHub Actions-ийн `ci` workflow `mvn -B verify` ажиллуулдаг. GitHub CI орчин нь Ubuntu дээр Temurin 17 ашигладаг; локал орчин Windows 11 тул Microsoft JDK 17 ашигласан. Локал Maven 3.10.3-ыг Apache-ийн албан ёсны архиваас татаж, SHA-512 шалгалтаар баталгаажуулсан.

## Бүтцийн зураглал

| Зам | Агуулга |
|---|---|
| `src/main/java/mn/edu/must/sqat/Calculator.java` | Тооны машины ажиллагаа |
| `src/test/java/mn/edu/must/sqat/CalculatorTest.java` | JUnit тестүүд |
| `.github/workflows/ci.yml` | GitHub Actions build workflow |
| `checkstyle.xml` | Checkstyle дүрмүүд |
| `pom.xml` | Maven, JUnit, Checkstyle, Surefire, JaCoCo тохиргоо |
| `review-checklist.md` | PR review-ийн зургаан чиглэл |
| `results/` | Командын бодит гаралт |

## Орон нутагт ажиллуулах

JDK 17 болон Maven суулгасны дараа төслийн root-д:

```bash
java -version
mvn -version
mvn -B verify
```

Хамаарал ба build-ийн урьдчилсан нөхцөл: `pom.xml`. Windows-ийн энэ орчинд WSL distribution байгаагүй тул локал баталгаажуулалтыг Windows дээр хийв.

## Хэсэг 1 — main хамгаалалт

`main` дээр PR шаардах хамгаалалт идэвхтэй. GitHub branch-protection тохиргоог API-аар уншиж баталгаажуулсан:

| Шаардлага | Тохиргоо |
|---|---|
| PR шаардах | Идэвхтэй |
| Шаардлагатай status check | `build` |
| Шинэчилсэн main-тай нийцүүлэх | Идэвхтэй |
| Required approvals | 0 (ганцаарчилсан хувилбар) |
| Admin-д үйлчлэх | Идэвхтэй |
| Force push / branch устгах | Хаалттай |

Шууд push хийх туршилтыг [`results/direct-push-rejected.txt`](results/direct-push-rejected.txt)-д хадгалсан. GitHub `GH006` болон “Changes must be made through a pull request” гэж няцаасан.

## Хэсэг 2 — PR #1: multiply, divide

[PR #1](https://github.com/tsegmid12/F.CSA313-lab15/pull/1) нь `multiply` болон `divide`-ыг нэмсэн. `divide` нь тэгт хуваахад `IllegalArgumentException("0-д хуваах боломжгүй")` шидэж, бүхэл тооны хуваалтын үр дүнг Java-гийн тэг рүү тайрах дүрмээр буцаана.

| Нотолгоо | Үр дүн |
|---|---|
| `results/mvn-verify-start.txt` | Starter baseline: 4 тест, 0 алдаа, 0 Checkstyle зөрчил, JaCoCo босго хангагдсан |
| `results/mvn-verify-pr1.txt` | PR #1-ийн эхний хувилбар: 10 тест, 0 алдаа |
| `results/mvn-verify-pr1-final.txt` | Хилийн нэмэлт кейстэй хувилбар: 12 тест, 0 алдаа, 0 Checkstyle зөрчил, JaCoCo босго хангагдсан |
| `results/clean-clone-verify.txt` | Remote feature branch-ийг шинэ түр хавтсанд clone хийж шалгасан: 12 тест ногоон |
| GitHub Actions | PR #1-ийн head `504c8fe` дээр `build` check амжилттай; branch protection дараагийн commit бүрд шинэ `build` check шаардана |

Тестүүд нэмэх/хасах/сөрөг үржвэр, бүхэл хуваалт, эерэг эсвэл сөрөг оролттой тэг рүү тайрах, тэгт хуваахад exception/message шалгана.

## Хэсэг 3 — Review

AI review-ийн ашигласан prompt, бодит review гаралт, хувилбарын мэдээллийн боломжит хязгаарыг [`review-ai.md`](review-ai.md)-д хадгалсан. Review-ийн хоёр нэмэлт хил хязгаарын саналын тестүүд одоогийн локал өөрчлөлтөд нэмэгдсэн. Оюутны өөрийн 1 цагийн завсарлагааны дараах checklist review, 2+ inline comment, шийдвэр/хариу одоогоор хийгдээгүй; эдгээрийг хийсэн гэж тайлагнаагүй.

## Хэсэг 4 — PR #2

PR #2-ын Checkstyle → JaCoCo улаан → ногоон CI дараалал одоогоор эхлээгүй. PR #1-ийн өөрийн review дуусаж, нэгтгэсний дараа PR #2-ын commit бүрийн бодит логийг `results/`-д нэмж README-ийн эцсийн тайланг шинэчилнэ.

## Төлөв

Локал PR #1 build одоогоор 12 тесттэй ногоон. Гэхдээ хүний self-review болон PR #2-ын улаан-ногоон CI түүх дутуу тул энэ README нь одоогийн явцыг тайлагнаж байгаа бөгөөд лабораторийн эцсийн шаардлага хангагдсан гэж мэдэгдэхгүй.
