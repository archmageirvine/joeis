package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;

/**
 * Partitions restricted by the indices of the prime factors of their parts.
 * @author Gregory Morse
 */
public class PrimeIndexPartitions extends Sequence0 {

  /** Conditions on the prime indices of parts greater than one. */
  public enum Mode {
    /** All indices must occur. */
    ALL,
    /** Each part must have at least one missing index. */
    MISSING,
    /** No index may occur. */
    NONE
  }

  private final List<int[]> mIndices = new ArrayList<>();
  private final boolean mStrict;
  private final boolean mOnes;
  private final Mode mMode;

  /**
   * Construct the sequence.
   * @param strict require distinct parts
   * @param ones allow parts equal to one
   * @param mode condition on prime indices
   */
  protected PrimeIndexPartitions(final boolean strict, final boolean ones, final Mode mode) {
    mStrict = strict;
    mOnes = ones;
    mMode = mode;
  }

  private boolean accept(final int[] p) {
    if (!mOnes && p[p.length - 1] == 1) {
      return false;
    }
    int prev = 0;
    for (final int v : p) {
      if (v > 1 && v != prev) {
        boolean missing = false;
        for (final int k : mIndices.get(v)) {
          if (PartitionUtils.isPart(p, k)) {
            if (mMode == Mode.NONE) {
              return false;
            }
          } else {
            if (mMode == Mode.ALL) {
              return false;
            }
            missing = true;
          }
        }
        if (mMode == Mode.MISSING && !missing) {
          return false;
        }
        prev = v;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    final int n = mIndices.size();
    mIndices.add(n == 0 ? null : PrimeIndexPredicateSequence.indices(n));
    if (n == 0) {
      return Z.ONE;
    }
    return mStrict ? DistinctPartsPartition.count(n, this::accept) : IntegerPartition.count(n, this::accept);
  }
}
