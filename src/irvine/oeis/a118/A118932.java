package irvine.oeis.a118;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A118932 E.g.f.: A(x) = exp( Sum_{n&gt;=0} x^(3^n)/3^((3^n -1)/2) ).
 * @author Sean A. Irvine
 */
public class A118932 extends EgfSequence {

  /** Construct the sequence. */
  public A118932() {
    super(0, RationalSeriesEnum.EXP.s(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        if (n == 0) {
          return Q.ZERO;
        }
        long m = n;
        while (m % 3 == 0) {
          m /= 3;
        }
        return m == 1 ? new Q(Z.ONE, Z.THREE.pow((n - 1) / 2)) : Q.ZERO;
      }
    }));
  }
}

