package irvine.oeis;

import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.a332.A332309;
import irvine.oeis.a332.A332310;
import irvine.oeis.a332.A332311;
import irvine.oeis.a357.A357237;
import junit.framework.TestCase;

/**
 * Tests periodic and Mersenne part sets against literal compositions.
 * @author Gregory Morse
 */
public class DistinctPartSetsTest extends TestCase {

  private static long literal(final int rest, final int used, final IntPredicate allowed) {
    if (rest == 0) {
      return 1;
    }
    long count = 0;
    for (int p = 1; p <= rest; ++p) {
      if (allowed.test(p) && (used & (1 << p)) == 0) {
        count += literal(rest - p, used | (1 << p), allowed);
      }
    }
    return count;
  }

  private static void check(final Sequence seq, final IntPredicate allowed) {
    for (int n = 0; n <= 16; ++n) {
      assertEquals(Z.valueOf(literal(n, 0, allowed)), seq.next());
    }
  }

  public void testAllowedSets() {
    check(new A332309(), n -> n % 3 != 0);
    check(new A332310(), n -> n % 4 != 0);
    check(new A332311(), n -> n % 5 != 0);
    check(new A357237(), n -> ((n + 1) & n) == 0);
  }
}
