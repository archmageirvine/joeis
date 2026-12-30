package irvine.oeis.a075;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt3Sequence;

/**
 * A075534 Number of increasing rooted trees where each node at height h has 0 or h+1 children.
 * @author Gregory Morse
 */
public class A075534 extends MemoryFunctionInt3Sequence<Z> {

  private int mN = 0;

  /** Construct the sequence. */
  public A075534() {
    super(1);
  }

  // Forests on n labels with k roots at height h. The least label is a root.
  @Override
  protected Z compute(final int n, final int k, final int h) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z sum = get(n - 1, k - 1, h);
    for (int j = h + 1; j <= n - k; ++j) {
      sum = sum.add(Binomial.binomial(n - 1, j).multiply(get(j, h + 1, h + 1)).multiply(get(n - 1 - j, k - 1, h)));
    }
    return sum;
  }

  @Override
  public Z next() {
    return get(++mN, 1, 0);
  }
}
