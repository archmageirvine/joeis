package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.z.Z;
import irvine.oeis.gf.EgfSequence;

/**
 * A178315 E.g.f.: A(x) = sqrt( Sum_{n&gt;=0} 2^(n(n+1)/2) * x^n/n! ).
 * @author Gregory Morse
 */
public class A178315 extends EgfSequence {

  /** Construct the sequence. */
  public A178315() {
    super(0, SQ.sqrt(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return new Q(Z.ONE.shiftLeft(n * (n + 1) / 2), Functions.FACTORIAL.z(n));
      }
    }));
  }
}
