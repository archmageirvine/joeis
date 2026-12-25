package irvine.oeis.a261;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A261594 G.f.: sqrt( Sum_{n&gt;=0} x^n * Sum_{k=0..n} C(n,k) * 2^(k*(k-1)) ).
 * @author Gregory Morse
 */
public class A261594 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A261594() {
    super(0, SQ.sqrt(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        Z sum = Z.ZERO;
        for (long k = 0; k <= n; ++k) {
          sum = sum.add(Binomial.binomial(n, k).shiftLeft(k * (k - 1)));
        }
        return new Q(sum);
      }
    }));
  }
}
