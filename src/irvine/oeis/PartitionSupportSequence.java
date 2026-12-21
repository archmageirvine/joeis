package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Enumerate admissible sets of distinct parts and sum over extra copies of their members.
 * @author Gregory Morse
 */
public abstract class PartitionSupportSequence extends AbstractSequence {

  private Z[] mCounts = new Z[0];
  private int mN;

  protected PartitionSupportSequence(final int offset) {
    super(offset);
    mN = offset;
  }

  /** Enumerate supports with minimum weight at most the given limit. */
  protected abstract void enumerate(int limit);

  /** Add x^weight times the product of 1/(1-x^part) over the support. */
  protected void addSupport(final int[] parts, final int size, final int weight) {
    final Z[] ways = new Z[mCounts.length - weight];
    Arrays.fill(ways, Z.ZERO);
    ways[0] = Z.ONE;
    for (int i = 0; i < size; ++i) {
      final int p = parts[i];
      for (int j = p; j < ways.length; ++j) {
        ways[j] = ways[j].add(ways[j - p]);
      }
    }
    for (int j = 0; j < ways.length; ++j) {
      mCounts[weight + j] = mCounts[weight + j].add(ways[j]);
    }
  }

  @Override
  public Z next() {
    if (mN >= mCounts.length) {
      mCounts = new Z[mN + 8];
      Arrays.fill(mCounts, Z.ZERO);
      enumerate(mCounts.length - 1);
    }
    return mCounts[mN++];
  }
}
