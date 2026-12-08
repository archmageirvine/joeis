package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.InversionSequenceMaxima.Bounds;
import irvine.oeis.a263.A263777;
import irvine.oeis.a279.A279554;
import irvine.oeis.a279.A279568;
import irvine.oeis.a279.A279572;
import junit.framework.TestCase;

/**
 * Compare the maximum and lower-bound transfer with literal triples.
 * @author Gregory Morse
 */
public class InversionSequenceMaximaTest extends TestCase {

  private interface Triple {
    boolean accepts(int a, int b, int c);
  }

  private static boolean allowed(final Bounds mode, final int a, final int b, final int c) {
    switch (mode) {
      case WEAK_WEAK:
        return a < c || b < c;
      case WEAK_STRICT:
        return a < c || b <= c;
      case STRICT_WEAK:
        return a <= c || b < c;
      case DISTINCT:
        return a <= c || b <= c || a == b;
      default:
        return a <= c || b <= c;
    }
  }

  private long count(final Triple rule, final int[] prefix, final int n) {
    if (n == prefix.length) {
      return 1;
    }
    long count = 0;
    for (int c = 0; c <= n; ++c) {
      boolean ok = true;
      for (int j = 1; j < n && ok; ++j) {
        for (int i = 0; i < j && ok; ++i) {
          ok = rule.accepts(prefix[i], prefix[j], c);
        }
      }
      if (ok) {
        prefix[n] = c;
        count += count(rule, prefix, n + 1);
      }
    }
    return count;
  }

  private void check(final Sequence seq, final Triple rule) {
    for (int n = 0; n <= 8; ++n) {
      assertEquals("n=" + n, Z.valueOf(count(rule, new int[n], 0)), seq.next());
    }
  }

  public void testLiteralTriples() {
    for (final Bounds mode : Bounds.values()) {
      check(new InversionSequenceMaxima(mode), (a, b, c) -> allowed(mode, a, b, c));
    }
  }

  public void testAlgebraicBranches() {
    check(new A279554(), (a, b, c) -> a == b || b == c || a < c);
    check(new A279568(), (a, b, c) -> b == c || a <= c);
    check(new A279572(), (a, b, c) -> a == b || b == c || a <= c);
  }

  public void testAvoid201Or210() {
    check(new A263777(), (a, b, c) -> !(b < c && c < a));
    check(new A263777(), (a, b, c) -> !(a > b && b > c));
  }
}
