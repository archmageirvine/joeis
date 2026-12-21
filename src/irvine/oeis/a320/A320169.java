package irvine.oeis.a320;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.EnrichedPTrees;

/**
 * A320169 Number of balanced enriched p-trees of weight n.
 * @author Gregory Morse
 */
public class A320169 extends Sequence1 {

  private final List<EnrichedPTrees.Forests> mLevels = new ArrayList<>();
  private int mN = 0;

  /** Contribution of a single leaf. */
  protected Z leaf(final int n) {
    return Z.ONE;
  }

  @Override
  public Z next() {
    // At weight 2^h the first tree of height h becomes available.
    if (Integer.bitCount(++mN) == 1) {
      final EnrichedPTrees.Forests level = new EnrichedPTrees.Forests();
      for (int k = 1; k < mN; ++k) {
        level.next(Z.ZERO);
      }
      mLevels.add(level);
    }
    Z trees = leaf(mN);
    Z total = trees;
    for (final EnrichedPTrees.Forests level : mLevels) {
      trees = level.next(trees);
      total = total.add(trees);
    }
    return total;
  }
}
