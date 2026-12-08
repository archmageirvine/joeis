package irvine.oeis.a198;

import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.z.Z;
import irvine.oeis.gf.NonlinearExponentialSequence;

/**
 * A198785 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} A(x^n) / A(-x^n) * x^n/n ).
 * @author Gregory Morse
 */
public class A198785 extends NonlinearExponentialSequence {

  /** Construct the sequence. */
  public A198785() {
    super(0, (k, b) -> SZ.substitute(SZ.divide(b, new AbstractInfiniteSeries<Z>() {
      @Override
      public Z coeff(final long n) {
        final Z value = b.coeff(n);
        return (n & 1) == 0 ? value : value.negate();
      }
    }), k));
  }
}
