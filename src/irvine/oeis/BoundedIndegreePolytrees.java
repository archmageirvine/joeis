package irvine.oeis;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Labeled polytrees with bounded in-degree.
 * @author Gregory Morse
 */
public class BoundedIndegreePolytrees extends Sequence1 {

  private final int mBound;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param bound upper bound on in-degree
   */
  public BoundedIndegreePolytrees(final int bound) {
    if (bound < 1) {
      throw new IllegalArgumentException();
    }
    mBound = bound;
  }

  // At a fixed root with k available incoming arcs, split off the branch
  // containing the least of the n remaining labels and choose its root.
  private final MemoryFunctionInt2<Z> mTrees = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (int j = 1; j <= n; ++j) {
        Z ways = get(j - 1, mBound - 1).multiply(get(n - j, k));
        if (k > 0) {
          ways = ways.add(get(j - 1, mBound).multiply(get(n - j, k - 1)));
        }
        sum = sum.add(Binomial.binomial(n - 1, j - 1).multiply(j).multiply(ways));
      }
      return sum;
    }
  };

  @Override
  public Z next() {
    return mTrees.get(++mN, mBound);
  }
}
