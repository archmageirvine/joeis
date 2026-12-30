package irvine.oeis.a319;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A319436 Number of palindromic plane trees with n nodes.
 * @author Gregory Morse
 */
public class A319436 extends Sequence1 {

  private final boolean mReduced;
  private final List<Z> mTrees = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param reduced exclude unary nodes
   */
  protected A319436(final boolean reduced) {
    mReduced = reduced;
    mTrees.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A319436() {
    this(false);
  }

  @Override
  public Z next() {
    final int n = mTrees.size();
    Z total = n == 1 ? Z.ONE : mReduced ? Z.ZERO : mTrees.get(n - 1);
    // Remove the matching outermost pair. In the reduced case, the
    // remaining root may temporarily have a single child.
    for (int j = 1; 2 * j < n; ++j) {
      final int k = n - 2 * j;
      final Z middle = mReduced ? mTrees.get(k).add(mTrees.get(k - 1)) : mTrees.get(k);
      total = total.add(mTrees.get(j).multiply(middle));
    }
    mTrees.add(total);
    return total;
  }
}
