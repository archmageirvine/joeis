package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayList;
import java.util.List;

/**
 * A317098 Number of series-reduced rooted trees with n unlabeled leaves where the number of distinct branches under each node is &lt;= 2.
 * @author Gregory Morse
 */
public class A317098 extends Sequence1 {
  private final List<Z> mTrees = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private final List<Z> mRepetitions = new ArrayList<>(List.of(Z.ZERO, Z.ONE));
  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    Z repeats = Z.ZERO;
    Z repeatedPairs = Z.ZERO;
    for (int d = 1; d <= mN / 2; ++d) {
      if (mN % d == 0) {
        repeats = repeats.add(mTrees.get(d));
        repeatedPairs = repeatedPairs.add(mTrees.get(d).multiply(mN / d - 1));
      }
    }
    Z paired = Z.ZERO;
    for (int j = 1; j < mN; ++j) {
      paired = paired.add(mRepetitions.get(j).multiply(mRepetitions.get(mN - j)));
    }
    final Z trees = repeats.add(paired.subtract(repeatedPairs).divide2());
    mTrees.add(trees);
    mRepetitions.add(trees.add(repeats));
    return trees;
  }
}
