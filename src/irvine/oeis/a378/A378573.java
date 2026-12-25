package irvine.oeis.a378;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.BilateralDivisorSequence;

/**
 * A378573 G.f. A(x) = Sum_{n=-oo..+oo} x^n * (1 + x^(3*n+1))^(2*n).
 * @author Gregory Morse
 */
public class A378573 extends BilateralDivisorSequence {

  /** Construct the sequence. */
  public A378573() {
    super(3, 1, 1);
  }

  @Override
  protected Z term(final long d, final long q) {
    if (d % 3 == 1) {
      return Binomial.binomial(2 * ((d - 1) / 3), (q - 1) / 3);
    }
    final long k = (d + 1) / 3;
    final long v = q - 6 * k + 1;
    return v < 0 ? Z.ZERO : Binomial.binomial(-2 * k, v / 3);
  }
}
