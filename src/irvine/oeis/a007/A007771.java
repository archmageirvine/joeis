package irvine.oeis.a007;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A007771 Values of Ehrhart polynomial of dilation by 2 of Relaxed Boolean Quadric Polytope of order 4.
 * @author Gregory Morse
 */
public class A007771 extends Sequence0 {

  private final int mOrder;
  private int mN = -1;

  A007771(final int order) {
    mOrder = order;
  }

  /** Construct the sequence. */
  public A007771() {
    this(4);
  }

  @Override
  public Z next() {
    ++mN;
    // At vertex i put t_i = min(x_i, 2n-x_i). Each pair variable has
    // 1 + min(t_i, t_j) choices. Assign vertices by increasing t.
    final Z[] counts = new Z[mOrder + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[mOrder] = Z.ONE;
    for (int t = 0; t <= mN; ++t) {
      for (int r = 1; r <= mOrder; ++r) {
        for (int k = 1; k <= r; ++k) {
          // Choose k of the remaining r vertices and settle all their edges.
          final int edges = k * (r - k) + k * (k - 1) / 2;
          final Z ways = Binomial.binomial(r, k).multiply(Z.valueOf(t + 1).pow(edges)).shiftLeft(t == mN ? 0 : k);
          counts[r - k] = counts[r - k].add(counts[r].multiply(ways));
        }
      }
    }
    return counts[0];
  }
}
