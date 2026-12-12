package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.HilbertCycles;
import irvine.oeis.Sequence;
import irvine.oeis.a302.A302782;
import junit.framework.TestCase;

/**
 * Tests of the Hilbert permutation and its cycle statistics.
 * @author Gregory Morse
 */
public class HilbertCyclesTest extends TestCase {

  public void testHilbertInverse() {
    final A163356 forward = new A163356();
    final A163355 inverse = new A163355();
    for (int n = 0; n < 4096; ++n) {
      assertEquals(Z.valueOf(n), inverse.a(forward.next()));
    }
  }

  public void testUnsignedBoundary() {
    final Z place = Z.ONE.shiftLeft(62);
    final Z expected = place.multiply(3).add(place.subtract(1).divide(3).multiply2());
    assertEquals(expected, new A163355().a(place));
    final Sequence fermiDiracInverse = new A302782();
    Z value = null;
    for (int n = 1; n <= 256; ++n) {
      value = fermiDiracInverse.next();
    }
    assertEquals(Z.ONE.shiftLeft(64).subtract(1), value);
  }

  public void testAntidiagonalInverses() {
    final Sequence[] f = {new A163357(), new A163359(), new A163907(), new A163917()};
    final DirectSequence[] inv = {DirectSequence.create(new A163358()), DirectSequence.create(new A163360()),
                                  DirectSequence.create(new A163908()), DirectSequence.create(new A163918())};
    for (int k = 0; k < f.length; ++k) {
      for (int n = 0; n < 256; ++n) {
        assertEquals(Z.valueOf(n), inv[k].a(f[k].next()));
      }
    }
  }

  public void testForest() {
    final DirectSequence f = DirectSequence.create(new A163356());
    for (int digits = 0; digits <= 6; ++digits) {
      final int lo = digits == 0 ? 0 : 1 << (2 * (digits - 1));
      final int hi = 1 << (2 * digits);
      long cycles = 0;
      long threes = 0;
      long maximum = 0;
      Z order = Z.ONE;
      for (int n = lo; n < hi; ++n) {
        // Count each forward orbit at its least member.
        int v = f.a(n).intValueExact();
        int period = 1;
        while (v > n) {
          v = f.a(v).intValueExact();
          ++period;
        }
        if (v == n) {
          ++cycles;
          if (period == 3) {
            ++threes;
          }
          maximum = Math.max(maximum, period);
          order = order.lcm(Z.valueOf(period));
        }
      }
      final HilbertCycles.Forest forest = HilbertCycles.forest(digits);
      assertEquals(cycles, forest.count());
      assertEquals(maximum, forest.maximum());
      assertEquals(order, forest.order());
      assertEquals(Z.valueOf(threes), HilbertCycles.threes(digits));
    }
  }
}
