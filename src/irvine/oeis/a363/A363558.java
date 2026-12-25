package irvine.oeis.a363;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.BilateralDivisorSequence;

/**
 * A363558 Expansion of g.f. A(x) = Sum_{n=-oo..+oo} x^n * (2 + x^n)^(2*n).
 * @author Gregory Morse
 */
public class A363558 extends BilateralDivisorSequence {

  private final Z mRadicand;

  /**
   * Construct the series with the square of the constant in its binomial.
   * @param radicand square of that constant
   */
  protected A363558(final long radicand) {
    super(1, 0, 1);
    mRadicand = Z.valueOf(radicand);
  }

  /** Construct the sequence. */
  public A363558() {
    this(4);
  }

  @Override
  protected Z term(final long k, final long q) {
    // At odd power 2h+1 of the constant, the terms with indices k and -(k-h) cancel.
    if ((q & 1) == 0) {
      return Z.ZERO;
    }
    final long j = q - 1;
    Z sum = j <= 2 * k ? Binomial.binomial(2 * k, j).multiply(mRadicand.pow(k - j / 2)) : Z.ZERO;
    final long m = q - 2 * k + 1;
    if (m >= 0) {
      sum = sum.add(Binomial.binomial(q, m).multiply(mRadicand.pow(m / 2)));
    }
    return sum;
  }
}
