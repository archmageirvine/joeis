package irvine.oeis.a212;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A212527 G.f. satisfies: A(x) = 1 + x*A(x)^2 / (A(I*x) * A(-I*x)).
 * @author Gregory Morse
 */
public class A212527 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A212527() {
    super((k, s) -> {
      if (k != 1) {
        return RING.zero();
      }
      // Substitute i*x in the even series A(x)A(-x).
      final Series<Z> product = RING.multiply(s, RING.substitute(s, RING.negate(RING.x())));
      final Series<Z> den = new AbstractInfiniteSeries<>() {
        @Override
        public Z coeff(final long n) {
          return (n & 2) == 0 ? product.coeff(n) : product.coeff(n).negate();
        }
      };
      return RING.divide(RING.pow(s, 2), den);
    });
  }
}
