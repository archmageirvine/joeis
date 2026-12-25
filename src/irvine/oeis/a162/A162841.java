package irvine.oeis.a162;

import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.z.Z;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A162841 G.f.: A(x) = sqrt( Sum_{n&gt;=0} 4^(n(n+1)/2)*x^n ).
 * @author Gregory Morse
 */
public class A162841 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A162841() {
    super(0, SQ.sqrt(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return new Q(Z.ONE.shiftLeft(n * (n + 1)));
      }
    }));
  }
}
