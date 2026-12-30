package irvine.oeis.a184;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000255;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A184180 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} whose shortest block is of length k (1 &lt;= k &lt;= n). A block of a permutation is a maximal sequence of consecutive integers which appear in consecutive positions. For example, the permutation 4512367 has 3 blocks: 45, 123, and 67. Its shortest block has length 2.
 * @author Gregory Morse
 */
public class A184180 extends BaseTriangle {

  private final DirectSequence mOrders = DirectSequence.create(0, new A000255());

  /** Construct the sequence. */
  public A184180() {
    super(1, 1, 1);
  }

  private Z atLeast(final int n, final int k) {
    Z sum = Z.ZERO;
    for (int m = 1; m <= n / k; ++m) {
      sum = sum.add(Binomial.binomial(n - (k - 1) * m - 1, m - 1).multiply(mOrders.a(m - 1)));
    }
    return sum;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return atLeast(n, k).subtract(atLeast(n, k + 1));
  }
}
