package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.z.Z;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A227293 G.f.: sqrt( Sum_{n&gt;=0} 4^n*x^(n^2) ).
 * @author Gregory Morse
 */
public class A227293 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A227293() {
    super(0, SQ.sqrt(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return Functions.SQRT.l(n) * Functions.SQRT.l(n) == n ? new Q(Z.ONE.shiftLeft(2 * Functions.SQRT.l(n))) : Q.ZERO;
      }
    }));
  }
}
