# Лаб 15 — Git workflow, PR review ба CI

- **Оюутан:** Э.Цэгмид
- **Оюутны код:** B232270107
- **Repository:** https://github.com/tsegmid12/F.CSA313-lab15
- **Үйлдлийн систем:** Windows 11
- **Java:** Microsoft OpenJDK 17.0.21.1
- **Maven:** Apache Maven 3.10.3
- **Хувилбарын бодит гаралт:** [`results/versions.txt`](results/versions.txt)

## Зорилго

Энэ Maven төсөл нь `Calculator`-ийн арифметик ажиллагааг JUnit-ээр шалгаж, GitHub Pull Request болон CI-ийн гурван хаалгыг харуулна: Checkstyle, Surefire тест, JaCoCo line coverage (80%-ийн босго). Бүх үр дүн нь бодит локал эсвэл GitHub Actions ажиллагааны гаралт; улаан CI үр дүнг устгаагүй, ногоон мэт болгон засварлаагүй.

## Repository бүтэц

| Зам | Агуулга |
|---|---|
| `src/main/java/mn/edu/must/sqat/Calculator.java` | Тооны машины ажиллагаа |
| `src/test/java/mn/edu/must/sqat/CalculatorTest.java` | JUnit 5 тестүүд |
| `.github/workflows/ci.yml` | GitHub Actions `build` workflow |
| `checkstyle.xml` | Checkstyle дүрмүүд |
| `pom.xml` | Java 17, JUnit, Checkstyle, Surefire, JaCoCo тохиргоо |
| `review-checklist.md` | PR review-ийн checklist |
| `review-ai.md` | AI review prompt, бодит гаралт, provenance-ийн хязгаар |
| `results/` | Хувилбар, локал build, PR болон Actions-ийн бодит нотолгоо |

## Орчны тохиргоо ба ажиллуулах

Локал хувилбарын бүрэн гаралт [`results/versions.txt`](results/versions.txt)-д бий. GitHub Actions нь `ubuntu-latest` дээр Temurin 17 ашиглаж, `mvn -B verify` ажиллуулдаг. Локал шалгалтыг Windows 11, Microsoft JDK 17.0.21.1, Apache Maven 3.10.3-аар хийсэн; Maven архивын SHA-512-г татсаны дараа шалгасан.

JDK 17 болон Maven суулгасны дараа repository root-д:

```powershell
java -version
mvn -version
mvn -B clean verify
```

GitHub Actions workflow-ийн бодит тохиргоо: [`.github/workflows/ci.yml`](.github/workflows/ci.yml). CI дараалал нь `validate` дээр Checkstyle, `test` дээр Surefire, `verify` дээр JaCoCo-г ажиллуулна. Coverage босго [`pom.xml`](pom.xml)-д 0.80 line coverage гэж тохируулсан.

## Branch strategy ба хамгаалалт

Ажлуудыг `feature/multiply-divide` болон `feature/percent` branch-уудаар хийж, PR үүсгэсэн. Одоогоор `main` дээр PR шаардсан хамгаалалт, required `build` status check, strict up-to-date check, admin-д үйлчлэх хамгаалалт идэвхтэй; force-push болон branch устгал хаалттай. Одоогийн тохиргоо required approval-ийг 0 гэж харуулж байгаа нь ганцаарчилсан хувилбарын тохиргоо. Энэ тохиргоо нь дор хаяж нэг хүний approval шаарддаг өөр хувилбарын шалгуурыг хангахгүй.

**Чухал түүхэн зөрүү:** эхний шууд push оролдлого хамгаалалтаар няцаагдсан нь [`results/direct-push-rejected.txt`](results/direct-push-rejected.txt)-д бий. Гэвч дараа нь хэрэглэгчийн хүсэлтээр хамгаалалтыг түр салгаж, `a3006d592fc08f004a8df9dc2b1e96d81b30c108` commit-ийг `main` руу шууд push хийсэн; GitHub үүний дараа PR #1-ийг merged гэж тэмдэглэсэн. Тухайн push-ийн Actions run [50258383835](https://github.com/tsegmid12/F.CSA313-lab15/actions/runs/50258383835) амжилттай байсан ч энэ нь шууд push-ийн rubric зөрчлийг арилгахгүй. Хамгаалалтыг буцаан идэвхжүүлсэн. Түүхийг өөрчлөх, force-push хийхгүй тул энэ зөрчлийг одоо буцааж нуух боломжгүй.

## PR #1 — Multiply ба divide

[PR #1](https://github.com/tsegmid12/F.CSA313-lab15/pull/1) нь `multiply`, `divide` ажиллагаа болон тестүүдийг нэмсэн. `divide` нь тэгт хуваахад `IllegalArgumentException` шидэж, бусад бүхэл тооны үр дүнг Java-гийн бүхэл хуваалтын дүрмээр буцаана.

| Нотолгоо | Бодит үр дүн |
|---|---|
| [`results/mvn-verify-start.txt`](results/mvn-verify-start.txt) | Starter baseline: 4 тест, 0 алдаа |
| [`results/mvn-verify-pr1.txt`](results/mvn-verify-pr1.txt) | PR #1 үеийн локал build: 10 тест |
| [`results/mvn-verify-pr1-final.txt`](results/mvn-verify-pr1-final.txt) | PR #1 final локал build: 12 тест, Checkstyle 0 зөрчил, JaCoCo босго хангагдсан |
| [`results/clean-clone-verify.txt`](results/clean-clone-verify.txt) | Өмнөх PR #1 feature branch дээр хийсэн clean-clone шалгалт: 12 тест |
| [`results/pr1/review-evidence.md`](results/pr1/review-evidence.md) | Хүний review-ийн бодит төлөв, оюутны хийх шаардлагатай алхам |

PR #1, #2 дээр хүний review байгаагүй. Ганцаарчилсан нөхцөлд заасан нөөц хувилбарыг дараа нь PR #4 дээр хэрэгжүүлсэн: нэг цагаас дээш завсарласны дараа өөрийн diff-ийг checklist-ээр шалгаж, хоёр inline finding бичсэн. Finding бүрт хариу бичиж засварыг commit хийж, хоёуланг resolved болгосны дараа ногоон CI-тай merge хийсэн. AI review болон finding бүрийн хүлээн зөвшөөрсөн/няцаасан шийдвэр [`review-ai.md`](review-ai.md)-д бий.

### Review findings-ийн бүртгэл

PR #4 дээр ганцаарчилсан нөөц хувилбарын дагуу оруулсан бодит inline findings:

| № | Эх файл, мөр | Review finding | GitHub төлөв |
|---|---|---|---|
| 1 | [`Calculator.java:26`](https://github.com/tsegmid12/F.CSA313-lab15/pull/4#discussion_r4977636207) | `divide`-ийн Javadoc нь zero болон overflow үед яг ямар exception шидэхийг тодорхойлоогүй. | Автор хүлээн авч @throws баримтжуулалт нэмсэн; хариу: [GitHub](https://github.com/tsegmid12/F.CSA313-lab15/pull/4#discussion_r4977642588); thread resolved |
| 2 | [`Calculator.java:32`](https://github.com/tsegmid12/F.CSA313-lab15/pull/4#discussion_r4977636221) | Overflow exception-ийн англи мессеж бусад монгол алдааны мессежтэй зөрсөн. | Автор хүлээн авч мессежийг монголчилж, тестэд баталгаажуулсан; хариу: [GitHub](https://github.com/tsegmid12/F.CSA313-lab15/pull/4#discussion_r4977642916); thread resolved |

## PR #2 — Checkstyle → JaCoCo → ногоон CI

[PR #2](https://github.com/tsegmid12/F.CSA313-lab15/pull/2) нь `feature/percent` merged болсон. Гурван тусдаа кодын commit болон GitHub Actions run нь улаан → улаан → ногоон дарааллыг бодитоор харуулна.

| Үе шат | Commit | GitHub Actions run | Бодит үр дүн | Гаралтын файл |
|---|---|---|---|---|
| 1 — зориудын Checkstyle зөрчил | [`78a154a`](https://github.com/tsegmid12/F.CSA313-lab15/commit/78a154aa7c953f92798f6904614ad18ade8ebea2) | [50259266151](https://github.com/tsegmid12/F.CSA313-lab15/actions/runs/50259266151) | 6 Checkstyle зөрчил; build уналаа | [`results/pr2/01-checkstyle-failure.txt`](results/pr2/01-checkstyle-failure.txt) |
| 2 — style зассан, тест нэмээгүй | [`98f1a6c`](https://github.com/tsegmid12/F.CSA313-lab15/commit/98f1a6cd42c2d2f48d65f3d37306fd4c5b3281fb) | [50259439293](https://github.com/tsegmid12/F.CSA313-lab15/actions/runs/50259439293) | Checkstyle ногоон; 12 тест ногоон; JaCoCo 0.70, шаардлага 0.80 тул build уналаа | [`results/pr2/02-jacoco-failure.txt`](results/pr2/02-jacoco-failure.txt) |
| 3 — `percentOf` тестүүд нэмсэн | [`ac71c0f`](https://github.com/tsegmid12/F.CSA313-lab15/commit/ac71c0f2b3e18d53b7a4faa705c0396988c640cb) | [50259638444](https://github.com/tsegmid12/F.CSA313-lab15/actions/runs/50259638444) | 14 тест, 0 failure/error/skipped; Checkstyle ногоон; JaCoCo босго хангагдсан; build ногоон | [`results/pr2/03-final-success.txt`](results/pr2/03-final-success.txt) |

Commit SHA, run холбоос, локал/remote логийн ялгааг [`results/pr2/commit-shas.md`](results/pr2/commit-shas.md)-д нэгтгэсэн. Локал үе шатны output тусдаа байна: [`01-checkstyle-local.txt`](results/pr2/01-checkstyle-local.txt), [`02-jacoco-local.txt`](results/pr2/02-jacoco-local.txt), [`03-final-success-local.txt`](results/pr2/03-final-success-local.txt). Нотолгоо ба README-г оруулсан `42245c4` commit-ийн Actions run [50260203644](https://github.com/tsegmid12/F.CSA313-lab15/actions/runs/50260203644) мөн амжилттай. Энэ нь гурван үе шатны кодын commit биш, баримт/нотолгооны commit юм. PR #2-ыг CI ногоон болсны дараа merge хийсэн; бодит хүний review/approval байгаагүй.

## PR #4 — Ганцаарчилсан review ба overflow засвар

[PR #4](https://github.com/tsegmid12/F.CSA313-lab15/pull/4) нь `multiply` болон `divide`-ийн `int` overflow-ийг ил тод `ArithmeticException` болгодог. Нэг цагаас дээш завсарласны дараа Files changed дээр өөрийн diff-ийг шалгаж хоёр бодит inline finding үлдээсэн. Finding бүрт автор хариулж, Javadoc болон монгол exception мессеж/тестийн засварыг тус тусдаа commit-оор оруулсан. Хоёр review thread resolved, `build` green болсон; Required approvals 0 тохиргоотой solo нөөц хувилбараар PR merged. AI review-ийн бүх олдвор, шийдвэр [review-ai.md](review-ai.md)-д хадгалагдсан.

### Улаан CI-ийн бодит логийн мөрүүд

| Gate | GitHub Actions логийн бодит мөр | Эх сурвалж |
|---|---|---|
| Checkstyle | `There are 6 errors reported by Checkstyle 9.3 with checkstyle.xml ruleset.` (`BUILD FAILURE`) | [`01-checkstyle-failure.txt:201`](results/pr2/01-checkstyle-failure.txt#L201), [`:209`](results/pr2/01-checkstyle-failure.txt#L209) |
| JaCoCo | `Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80` (`BUILD FAILURE`) | [`02-jacoco-failure.txt:241`](results/pr2/02-jacoco-failure.txt#L241), [`:243`](results/pr2/02-jacoco-failure.txt#L243) |

## Эцсийн локал баталгаажуулалт

PR #2-ын Stage 3 код дээр `mvn -B clean verify` бодитоор ажиллуулсан. [`results/final-verification.txt`](results/final-verification.txt)-ийн гаралт: Checkstyle 0 зөрчил, 14 тест бүгд амжилттай, skipped 0, JaCoCo босго хангагдсан, `BUILD SUCCESS`. Энэхүү локал шалгалт нь `ac71c0f2b3e18d53b7a4faa705c0396988c640cb` кодын хувилбарт хамаарна.

Remote `feature/percent` branch-ийг шинэ түр хавтсанд clone хийж, cloned HEAD `42245c4` дээр `mvn -B clean verify` ажиллуулсан. [`results/pr2/clean-clone-verify.txt`](results/pr2/clean-clone-verify.txt)-д бодит гаралт бий: 14 тест, 0 failure/error/skipped, Checkstyle 0 зөрчил, JaCoCo босго хангагдсан, `BUILD SUCCESS`. Өмнөх [`results/clean-clone-verify.txt`](results/clean-clone-verify.txt) нь PR #1-ийн 12 тесттэй clean-clone шалгалт тул тусдаа хэвээр хадгалсан.

## Нотолгооны хавтас

```text
results/
├── versions.txt
├── final-verification.txt
├── direct-push-rejected.txt
├── clean-clone-verify.txt
├── mvn-verify-start.txt
├── mvn-verify-pr1.txt
├── mvn-verify-pr1-final.txt
├── pr1/
│   └── review-evidence.md
└── pr2/
    ├── 01-checkstyle-failure.txt
    ├── 01-checkstyle-local.txt
    ├── 02-jacoco-failure.txt
    ├── 02-jacoco-local.txt
    ├── 03-final-success.txt
    ├── 03-final-success-local.txt
    ├── clean-clone-verify.txt
    └── commit-shas.md
```

`results/pr2/*-failure.txt` болон `03-final-success.txt` нь GitHub Actions job log-оос хадгалсан бодит remote output; `*-local.txt` нь локал Maven ажиллагааны output. `results/final-verification.txt` нь эцсийн локал `mvn -B clean verify` гаралт.

## Шаардлагын үнэлгээ

| Шаардлага | Төлөв | Нотолгоо / үлдсэн ажил |
|---|---|---|
| Public repository, Teams Assignment-д хугацаанд нь Turn in | NOT VERIFIED | Repository: https://github.com/tsegmid12/F.CSA313-lab15; Teams Turn in-ийг зөвхөн оюутан баталгаажуулна |
| `main` хамгаалалт + `results/direct-push-rejected.txt` | PASS | PR шаарддаг, `build` required; бодит rejected push нотолгоо файлд байна |
| PR #1: What/Why/How, multiply/divide, `assertThrows`, ногоон CI, merged | PASS | PR body-д What/Why/How; 12 тест, `assertThrows`, ногоон CI; GitHub merged гэж бүртгэсэн. Merge нь protection-ийг түр салгасан шууд push-ийн дараа болсон |
| Review: 2+ бодит inline finding, авторын reply/fix, шаардлагатай approval | PASS (solo fallback) | PR #4 дээр 2 inline finding, авторын хариу/засвар, resolved threads, ногоон CI-тай merge; AI шийдвэрүүд `review-ai.md`-д |
| PR #2: 3+ commit, Checkstyle улаан → JaCoCo улаан → ногоон, merge | PASS | Гурван үе шатны commit, бодит лог, ногоон CI, merged PR #2 байна; хүний review тусдаа шаардлага хэвээр |
| README: findings хүснэгт, хоёр улаан CI логийн мөр, 6–8 өгүүлбэрийн дүгнэлт | PASS | Бодит review findings, хоёр red CI логийн мөр, 8 өгүүлбэрийн дүгнэлттэй |
| Эцсийн локал Maven verify | PASS | 14 тест, Checkstyle 0, JaCoCo босго хангагдсан; `results/final-verification.txt` |
| PR #2 Stage 3 clean clone | PASS | Remote `feature/percent`, cloned HEAD `42245c4`; `results/pr2/clean-clone-verify.txt` |

## Оюутны хийх үлдсэн алхмууд

1. PR #1 болон PR #2 аль хэдийн merged болсон тул 2+ хүний inline finding, авторын хариу/засварын шаардлагыг багшаас хэрхэн нөхөхийг тодруулах.
2. Teams Assignment-д хугацаандаа Turn in хийсэн эсэхээ баталгаажуулах; хугацаа хаагдсан бол нөхөн Turn in боломжгүй.


## Дүгнэлт

Энэ ажлаар Checkstyle, JUnit болон JaCoCo нь өөр өөр асуудлыг илрүүлдгийг CI-ийн бодит гурван үе шатаар харууллаа. PR #2-ын эхний commit Checkstyle-ийн зургаан зөрчлөөс болж унасан. Style зассаны дараа JaCoCo-ийн 0.70 хамралт 0.80 босго хүрээгүй тул build дахин унасан. `percentOf`-ийн тестүүд нэмсний дараа 14 тест, Checkstyle болон JaCoCo ногоон болсон. Локал болон clean-clone verify шалгалтууд мөн амжилттай дууссан. Хамгаалалтыг түр салгаж `main` руу шууд push хийсэн түүхийг өөрчлөх боломжгүй. Ганцаарчилсан нөөц review-г PR #4 дээр хийж, хоёр finding-д хариулж засварлаад green CI-тай merge хийсэн; AI шийдвэрүүд `review-ai.md`-д бий. Teams-д хугацаандаа Turn in хийсэн эсэх нотлогдоогүй тул нийт үнэлгээ **FAIL** хэвээр байна.
