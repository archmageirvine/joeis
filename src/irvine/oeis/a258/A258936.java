package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.BilateralDivisorSequence;

/**
 * A258936 G.f.: Sum_{n=-oo..+oo} x^n * (1 - 2^n*x^n)^n.
 * @author Gregory Morse
 */
public class A258936 extends BilateralDivisorSequence {

  private final boolean mFibonacci;

  /**
   * Construct the sum with a choice of weights.
   * @param fibonacci use Fibonacci weights
   */
  protected A258936(final boolean fibonacci) {
    super(1, 0, fibonacci ? 1 : -1);
    mFibonacci = fibonacci;
  }

  /** Construct the sequence. */
  public A258936() {
    this(false);
  }

  @Override
  protected Z term(final long k, final long q) {
    Z sum = Z.ZERO;
    if (q - 1 <= k) {
      final Z c = Binomial.binomial(k, q - 1);
      final Z t = mFibonacci ? c.multiply(Functions.FIBONACCI.z(k + 1)) : c.shiftLeft(k * (q - 1));
      sum = (q & 1) == 1 ? t : t.negate();
    }
    if (q >= k - 1) {
      final Z c = Binomial.binomial(q, q - k + 1);
      if (mFibonacci) {
        return sum.add(c.multiply(Functions.FIBONACCI.z(k - 1)));
      }
      final Z t = c.shiftLeft(k * (q + 1));
      sum = (k & 1) == 0 ? sum.add(t) : sum.subtract(t);
    }
    return sum;
  }
}
