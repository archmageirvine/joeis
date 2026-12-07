package irvine.oeis.a118;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.z.Z;
import irvine.oeis.gf.GfSequence;

/**
 * A118410 G.f. A(x) = Sum_{n&gt;=0} a(n)*x^n/2^(n*(n-1)/2) satisfies: A(x) = Sum_{n&gt;=0} A(x)^n*x^n/2^(n*(n-1)/2).
 * @author Sean A. Irvine
 */
public class A118410 extends GfSequence {

  /** Construct the sequence. */
  public A118410() {
    super(0, SQ.shift(SQ.reversion(SQ.divide(SQ.x(), new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return new Q(Z.ONE, Z.ONE.shiftLeft(n * (n - 1) / 2));
      }
    })), -1));
  }
}

