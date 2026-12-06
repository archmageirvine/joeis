package irvine.oeis.a211;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;

/**
 * A211893 G.f.: exp( Sum_{n&gt;=1} 3 * Jacobsthal(n)^n * x^n/n ), where Jacobsthal(n) = A001045(n).
 * @author Sean A. Irvine
 */
public class A211893 extends GfSequence {

  /** Construct the sequence. */
  public A211893() {
    super(0, RationalSeriesEnum.EXP.s(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return n == 0 ? Q.ZERO : new Q(Z.ONE.shiftLeft(n).subtract(Z.NEG_ONE.pow(n)).pow(n), Z.THREE.pow(n - 1).multiply(n));
      }
    }));
  }
}

