package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a090.A090822;
import irvine.oeis.a191.A191450;
import irvine.oeis.a254.A254047;
import irvine.oeis.a254.A254051;
import irvine.oeis.a254.A254052;
import irvine.oeis.a276.A276945;
import irvine.oeis.a276.A276946;
import irvine.oeis.a277.A277880;
import irvine.oeis.a277.A277881;
import irvine.oeis.a277.A277882;
import irvine.oeis.a277.A277883;
import junit.framework.TestCase;

/**
 * Checks the exact optimizations for suffix repeats and dispersion inverses.
 * @author Gregory Morse
 */
public class StockTransformFastTest extends TestCase {

  private static int slowCurling(final List<Integer> word) {
    final int n = word.size();
    int best = 1;
    for (int p = 1; p <= n / 2; ++p) {
      final List<Integer> last = word.subList(n - p, n);
      int k = 1;
      while ((k + 1) * p <= n && last.equals(word.subList(n - (k + 1) * p, n - k * p))) {
        ++k;
      }
      best = Math.max(best, k);
    }
    return best;
  }

  public void testCurling() {
    final List<Integer> slow = new ArrayList<>();
    final Sequence seq = new A090822();
    for (int i = 0; i < 512; ++i) {
      final int want = slowCurling(slow);
      assertEquals(Z.valueOf(want), seq.next());
      slow.add(want);
    }
  }

  private void checkInverse(final Sequence forward, final Sequence inverse, final int terms) {
    final DirectSequence f = DirectSequence.create(forward);
    for (int n = 1; n <= terms; ++n) {
      assertEquals(Z.valueOf(n), f.a(inverse.next()));
    }
  }

  public void testDispersionInverses() {
    checkInverse(new A191450(), new A254047(), 18);
    checkInverse(new A254051(), new A254052(), 18);
    checkInverse(new A276945(), new A276946(), 8);
    checkInverse(new A277880(), new A277881(), 18);
    checkInverse(new A277882(), new A277883(), 18);
  }
}
