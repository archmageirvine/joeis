package irvine.oeis.a341;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000005;

/**
 * A341373 G.f. A(x) = Sum_{n&gt;=0} a(n)*x^n satisfies: [Sum_{n&gt;=0} x^n/(1 - x^(n+1))]^2 = Sum_{n&gt;=0} a(n)*x^n/(1 - x^(n+1))^2.
 * @author Gregory Morse
 */
public class A341373 extends Sequence0 {

  private final List<Z> mTerms = new ArrayList<>();
  private final int mPower;
  private final Sequence mCoefficients;

  /**
   * Construct the sequence for a given power.
   * @param power exponent of the Lambert series
   */
  protected A341373(final int power) {
    mPower = power;
    Sequence s = new A000005();
    for (int k = 1; k < power; ++k) {
      s = new ConvolutionSequence(0, s, new A000005());
    }
    mCoefficients = s;
  }

  /** Construct the sequence. */
  public A341373() {
    this(2);
  }

  @Override
  public Z next() {
    final int n = mTerms.size() + 1;
    Z t = mCoefficients.next();
    // In degree n-1 the term indexed by d-1 contributes only for d dividing n.
    for (int d = 1; d <= n / 2; ++d) {
      if (n % d == 0) {
        t = t.subtract(mTerms.get(d - 1).multiply(Binomial.binomial(n / d + mPower - 2, mPower - 1)));
      }
    }
    mTerms.add(t);
    return t;
  }
}
