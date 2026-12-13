package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.z.Z;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A348207 Product_{n&gt;=1} (1 + a(n)*x^n/(n!)^2) = BesselI(0,2*sqrt(x)).
 * @author Gregory Morse
 */
public class A348207 extends InversePowerProduct {

  /** Construct the sequence. */
  public A348207() {
    super(new AbstractInfiniteSeries<Q>() {
      @Override
      public Q coeff(final long n) {
        return new Q(Z.ONE, Functions.FACTORIAL.z(n).square());
      }
    }, false, (n, q) -> integer(q.multiply(Functions.FACTORIAL.z(n).square())));
  }
}
