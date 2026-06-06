package lila.web

import lila.core.config.BaseUrl

class ReferrerRedirectTest extends munit.FunSuite:

  def r = new ReferrerRedirect(BaseUrl("https://playchess.hsrprojects.org"))
  def valid(ref: String) = r.valid(ref).map(_.value)

  test("be valid"):
    assertEquals(valid("/tournament"), Some("https://playchess.hsrprojects.org/tournament"))
    assertEquals(valid("/@/neio"), Some("https://playchess.hsrprojects.org/@/neio"))
    assertEquals(valid("/@/Neio"), Some("https://playchess.hsrprojects.org/@/Neio"))
    assertEquals(valid("/"), Some("https://playchess.hsrprojects.org/"))
    assertEquals(valid("https://playchess.hsrprojects.org/tournament"), Some("https://playchess.hsrprojects.org/tournament"))
    assertEquals(
      valid("https://playchess.hsrprojects.org/?a_a=b-b&C[]=#hash"),
      Some("https://playchess.hsrprojects.org/?a_a=b-b&C[]=#hash")
    )
    assertEquals(valid("/api"), Some("https://playchess.hsrprojects.org/api"))
    assertEquals(valid("/something/api/something"), Some("https://playchess.hsrprojects.org/something/api/something"))

  test("be invalid"):
    assertEquals(valid(""), None)
    assertEquals(valid("//foo.playchess.hsrprojects.org"), None)
    assertEquals(valid("ftp://playchess.hsrprojects.org/tournament"), None)
    assertEquals(valid("https://evil.com"), None)
    assertEquals(valid("https://evil.com/foo"), None)
    assertEquals(valid("//evil.com"), None)
    assertEquals(valid("//playchess.hsrprojects.org.evil.com"), None)
    assertEquals(valid("/\t/evil.com"), None)
    assertEquals(valid("/ /evil.com"), None)
    assertEquals(valid("http://playchess.hsrprojects.org/"), None) // downgrade to http
    assertEquals(valid("/login"), None)
    assertEquals(valid("/account/personal-data"), None)
    assertEquals(valid("/api/games/user/Cammy"), None)
    assertEquals(valid("/api/broadcast/abcdefgh"), None)
    assertEquals(valid("https://playchess.hsrprojects.org/api/broadcast/abcdefgh"), None)
    assertEquals(valid("https://playchess.hsrprojects.org/something.pgn"), None)
    assertEquals(valid("https://playchess.hsrprojects.org/swiss/abcdefgh.trf"), None)
    assertEquals(valid("https://playchess.hsrprojects.org/games/export/Cammy"), None)
