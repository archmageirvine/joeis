package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.a090.A090252;
import irvine.oeis.a247.A247665;
import irvine.oeis.a249.A249559;
import irvine.oeis.a354.A354790;
import junit.framework.TestCase;

/**
 * Compare the prime search with the unrestricted scanning definition.
 * @author Gregory Morse
 */
public class TwoUpTest extends TestCase {

  private void check(final Sequence seq, final long first, final long start, final boolean squareFree) {
    final List<Long> terms = new ArrayList<>();
    final Set<Long> used = new HashSet<>();
    for (int n = 1; n <= 300; ++n) {
      long k = n == 1 ? first : start;
      while (true) {
        boolean ok = !used.contains(k) && (!squareFree || Predicates.SQUARE_FREE.is(k));
        for (int j = (n - 1) / 2; ok && j < n - 1; ++j) {
          ok = Functions.GCD.l(terms.get(j), k) == 1;
        }
        if (ok) {
          break;
        }
        ++k;
      }
      assertEquals(k, seq.next().longValueExact());
      terms.add(k);
      used.add(k);
    }
  }

  public void testTwoUp() {
    check(new A090252(), 1, 1, false);
    check(new A247665(), 2, 2, false);
    check(new A249559(), 3, 2, false);
    check(new A354790(), 1, 1, true);
  }
}
