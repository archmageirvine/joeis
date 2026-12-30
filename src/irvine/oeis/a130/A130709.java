package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A130709 Number of compositions of n such that the largest part is coprime to every other part.
 * @author Gregory Morse
 */
public class A130709 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A130709() {
    super((k, s) -> {
      if (k == 1) {
        return RING.inverse(RING.subtract(RING.one(), RING.x()));
      }
      Series<Z> den = RING.one();
      for (long j = 1; j < k; ++j) {
        if (Functions.GCD.l(j, k) == 1) {
          den = RING.subtract(den, RING.monomial(j));
        }
      }
      return RING.inverse(RING.pow(den, 2));
    });
  }
}
