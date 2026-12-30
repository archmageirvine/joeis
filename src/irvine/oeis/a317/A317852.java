package irvine.oeis.a317;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A317852 Number of plane trees with n nodes where the sequence of branches directly under any given node is aperiodic, meaning its cyclic permutations are all different.
 * @author Gregory Morse
 */
public class A317852 extends Sequence1 {

  private final List<Z> mTrees = new ArrayList<>();
  private final List<Z> mForests = new ArrayList<>();

  /** Construct the sequence. */
  public A317852() {
    mTrees.add(Z.ZERO);
    mForests.add(Z.ONE);
  }

  @Override
  public Z next() {
    final int n = mTrees.size() - 1;
    if (n == 0) {
      mTrees.add(Z.ONE);
      return Z.ONE;
    }
    Z forests = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      forests = forests.add(mTrees.get(k).multiply(mForests.get(n - k)));
    }
    mForests.add(forests);
    // Every nonempty forest is a repetition of a unique aperiodic forest.
    Z total = forests;
    for (int d = 1; d <= n / 2; ++d) {
      if (n % d == 0) {
        total = total.subtract(mTrees.get(d + 1));
      }
    }
    mTrees.add(total);
    return total;
  }
}
