package irvine.oeis;

import irvine.factor.util.EulerianDivisorSums;
import irvine.math.z.Z;
import irvine.oeis.a027.A027052;
import irvine.oeis.a160.A160999;
import irvine.oeis.a209.A209246;
import irvine.oeis.a277.A277820;
import irvine.oeis.a277.A277821;
import irvine.oeis.a325.A325814;
import irvine.oeis.a325.A325977;
import irvine.oeis.a325.A325978;
import junit.framework.TestCase;

/**
 * Tests for variable row boundaries and the direct inverse.
 * @author Gregory Morse
 */
public class StockTransformFollowthroughTest extends TestCase {

  public void testWideningRows() {
    final Sequence table = new A027052();
    final Sequence sums = new A160999();
    for (int n = 0; n < 15; ++n) {
      Z total = Z.ZERO;
      for (int k = 0; k <= 2 * n; ++k) {
        total = total.add(table.next());
      }
      assertEquals(total, sums.next());
    }
  }

  public void testTriangularStarts() {
    final Sequence sums = new A209246();
    for (long n = 1; n <= 200; ++n) {
      long total = 0;
      for (long k = 1; k * (k + 1) / 2 <= n; ++k) {
        final long d = n - k * (k + 1) / 2;
        if (d % k == 0) {
          total += 2 * d / k + 1;
        }
      }
      assertEquals(Z.valueOf(total), sums.next());
    }
  }

  public void testArrayInverse() {
    final Sequence inverse = new A277821();
    final DirectSequence forward = DirectSequence.create(new A277820());
    for (long n = 1; n <= 128; ++n) {
      assertEquals(Z.valueOf(n), forward.a(inverse.next()));
    }
  }

  public void testDirectDivisorSums() {
    final Sequence a = new A325814();
    final Sequence b = new A325977();
    final Sequence c = new A325978();
    for (long n = 1; n <= 200; ++n) {
      final Z value = Z.valueOf(n);
      assertEquals(a.next(), EulerianDivisorSums.nonunitaryComplement(value));
      assertEquals(b.next(), EulerianDivisorSums.averageExcess(value));
      assertEquals(c.next(), EulerianDivisorSums.averageComplement(value));
    }
  }
}
