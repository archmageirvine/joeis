package irvine.oeis.a401;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A401251 Number of compositions of n such that each part divides the number of parts.
 * @author Gregory Morse
 */
public class A401251 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A401251() {
    super((k, s) -> {
      Series<Z> sum = RING.zero();
      for (long d = 1; d <= k; ++d) {
        if (k % d == 0) {
          sum = RING.add(sum, RING.monomial(d - 1));
        }
      }
      return RING.pow(sum, k);
    });
  }
}
