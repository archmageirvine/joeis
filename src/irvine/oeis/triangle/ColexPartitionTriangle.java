package irvine.oeis.triangle;

import java.util.Collections;
import java.util.Iterator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Statistics on integer partitions in the order of A194602 within each row.
 * @author Gregory Morse
 */
public abstract class ColexPartitionTriangle extends AbstractSequence {

  private final boolean mNoOnes;
  private int mN;
  private Iterator<int[]> mRow = Collections.emptyIterator();

  /**
   * Construct the triangle.
   * @param offset sequence offset
   * @param first first row
   * @param noOnes omit partitions containing ones after the initial row
   */
  protected ColexPartitionTriangle(final int offset, final int first, final boolean noOnes) {
    super(offset);
    mN = first - 1;
    mNoOnes = noOnes;
  }

  /**
   * Compute the statistic for a partition.
   * @param n row
   * @param p parts in nonincreasing order
   * @return value at this partition
   */
  protected abstract Z compute(int n, int[] p);

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mRow = ColexPartitionStatistic.partitions(++mN, mNoOnes).iterator();
    }
    return compute(mN, mRow.next());
  }
}
