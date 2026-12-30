package irvine.oeis.a036;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt3Sequence;

/**
 * A036794 Number of sequences of length n with a_{i-1} &lt; a_i &lt;= a_1 + ... + a_{i-1} + 1.
 * @author Gregory Morse
 */
public class A036794 extends MemoryFunctionInt3Sequence<Z> {

  private int mN = 0;

  /** Construct the sequence. */
  public A036794() {
    super(1);
  }

  // Count n further terms after x, with y the sum preceding x.
  @Override
  protected Z compute(final int n, final int x, final int y) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    if (x > n || y > n) {
      // Summing a polynomial over affine bounds raises its total degree by at most one.
      // Thus the (n+1)-st difference in either argument vanishes.
      for (int k = 1; k <= n + 1; ++k) {
        final Z t = x > n ? get(n, x - k, y) : get(n, x, y - k);
        sum = sum.signedAdd((k & 1) == 1, Binomial.binomial(n + 1, k).multiply(t));
      }
    } else {
      for (int k = 1; k <= y + 1; ++k) {
        sum = sum.add(get(n - 1, x + k, x + y));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return get(mN++, 1, 0);
  }
}
