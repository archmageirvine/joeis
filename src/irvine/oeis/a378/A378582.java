package irvine.oeis.a378;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.BilateralDivisorSequence;

/**
 * A378582 G.f. Sum_{n=-oo..+oo} (x^n - x)^(n+1).
 * @author Gregory Morse
 */
public class A378582 extends BilateralDivisorSequence {

  /** Construct the sequence. */
  public A378582() {
    super(1, -2, 2, -1, 1);
  }

  @Override
  protected Z term(final long d, final long q) {
    final Z c = Binomial.binomial(d + 2, q - 1);
    Z sum = ((d + q) & 1) == 0 ? c.negate() : c;
    if (d >= 3 && q >= d - 3) {
      sum = sum.add(Binomial.binomial(q, q - d + 3));
    }
    return sum;
  }
}
