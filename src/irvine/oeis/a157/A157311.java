package irvine.oeis.a157;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunction1Sequence;

/**
 * A157311 G.f.: exp( Sum_{n&gt;=1} a(n)*x^n/n ) = Product_{n&gt;=1} (1 + a(n-1)*x^n).
 * @author Gregory Morse
 */
public class A157311 extends MemoryFunction1Sequence<Z> {

  private int mN = -1;
  private final boolean mAlternating;

  /** Construct the sequence. */
  public A157311() {
    this(true);
  }

  /**
   * Construct the sequence.
   * @param alternating use alternating signs in the logarithmic derivative
   */
  protected A157311(final boolean alternating) {
    super(0);
    mAlternating = alternating;
  }

  @Override
  protected Z compute(final int n) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int k = d.intValue();
      final Z t = get(k - 1).pow(n / k).multiply(k);
      sum = mAlternating && ((n / k) & 1) == 0 ? sum.subtract(t) : sum.add(t);
    }
    return sum;
  }

  @Override
  public Z next() {
    return get(++mN);
  }
}
