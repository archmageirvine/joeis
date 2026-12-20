package irvine.oeis.a002;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A002599 A generalized partition function.
 * @author Sean A. Irvine
 */
public class A002599 extends MemoryFunctionInt2Sequence<Z> {

  private int mN = 0;

  protected A002599(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A002599() {
    this(1);
  }

  protected int limit() {
    return 5;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k <= 1) {
      return Z.ONE;
    }
    // Distribute j copies of part k among its k colors.
    Z sum = Z.ZERO;
    for (int j = 0; j <= n / k; ++j) {
      sum = sum.add(get(n - j * k, k - 1).multiply(Binomial.binomial(k + j - 1, j)));
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    return get(Math.max(limit(), mN), Math.min(limit(), mN));
  }
}
