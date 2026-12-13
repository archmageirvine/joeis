package irvine.oeis;

import irvine.math.z.Z;

/**
 * Circle sizes where a fixed count gives the first or the last person as survivor.
 * @author Gregory Morse
 */
public class FixedJosephusPositions extends Sequence1 {

  private final int mCount;
  private final boolean mFirst;
  private Z mSize = Z.ONE;
  private Z mGap = Z.ONE;

  /**
   * Construct the sequence.
   * @param count fixed counting step, greater than 1
   * @param first select the first person rather than the last
   */
  public FixedJosephusPositions(final int count, final boolean first) {
    mCount = count;
    mFirst = first;
  }

  @Override
  public Z next() {
    while (true) {
      final Z start = mSize;
      final Z gap = mGap;
      // Before the next wrap the survivor advances by count at each size.
      final Z advance = gap.subtract(1).divide(mCount - 1L);
      final Z end = start.add(advance);
      final long endGap = gap.subtract(1).mod(mCount - 1L) + 1;
      mSize = end.add(1);
      mGap = mSize.subtract(Z.valueOf(mCount - 1 - endGap).mod(mSize));
      if (mFirst ? gap.equals(start) : endGap == 1) {
        return mFirst ? start : end;
      }
    }
  }
}
