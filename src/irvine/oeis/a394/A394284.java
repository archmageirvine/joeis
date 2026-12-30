package irvine.oeis.a394;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A394284 Triangle read by rows: T(n,k) is the number of ordered rooted trees with non-root node weights summing to n that have k non-root nodes; such that the root has weight 0, non-root nodes have positive integer weights, and only nodes of even weight can have branches.
 * @author Gregory Morse
 */
public class A394284 extends Triangle {

  private final int mParity;

  /**
   * Construct the triangle.
   * @param parity required parity of the weight of an internal non-root node
   */
  protected A394284(final int parity) {
    mParity = parity;
  }

  /** Construct the sequence. */
  public A394284() {
    this(0);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int i = 0; i < k; ++i) {
      // Narayana number for i internal non-root nodes. Give these nodes
      // their minimum weights, then distribute pairs and unrestricted units.
      final int left = n - k - (1 - mParity) * i;
      if (left >= 0) {
        final Z trees = Binomial.binomial(k, i).multiply(Binomial.binomial(k, i + 1)).divide(k);
        Z ways = Z.ZERO;
        for (int j = 0; j <= (i == 0 ? 0 : left / 2); ++j) {
          final Z pairs = j == 0 ? Z.ONE : Binomial.binomial(i + j - 1, j);
          ways = ways.add(pairs.multiply(Binomial.binomial(left - 2 * j + k - i - 1, k - i - 1)));
        }
        sum = sum.add(trees.multiply(ways));
      }
    }
    return sum;
  }
}
