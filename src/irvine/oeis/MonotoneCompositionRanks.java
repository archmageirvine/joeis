package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;

/**
 * Ranks in standard order of strictly monotone compositions.
 * @author Gregory Morse
 */
public class MonotoneCompositionRanks extends Sequence1 {
  private final boolean mIncreasing;
  private int mWeight = 0;
  private Iterator<Z> mRanks = Collections.singleton(Z.ZERO).iterator();

  /**
   * Select the order of the parts in each composition.
   * @param increasing true for strictly increasing parts, false for decreasing parts
   */
  protected MonotoneCompositionRanks(final boolean increasing) {
    mIncreasing = increasing;
  }

  @Override
  public Z next() {
    if (!mRanks.hasNext()) {
      final DistinctPartsPartition partitions = new DistinctPartsPartition(++mWeight);
      final List<Z> ranks = new ArrayList<>();
      int[] parts;
      while ((parts = partitions.next()) != null) {
        int length = 0;
        Z rank = Z.ZERO;
        for (int k = 0; k < parts.length; ++k) {
          length += parts[mIncreasing ? k : parts.length - 1 - k];
          rank = rank.setBit(length - 1);
        }
        ranks.add(rank);
      }
      Collections.sort(ranks);
      mRanks = ranks.iterator();
    }
    return mRanks.next();
  }
}
