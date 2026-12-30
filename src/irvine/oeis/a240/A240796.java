package irvine.oeis.a240;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000670;

/**
 * A240796 Total number of occurrences of the pattern 1&lt;2 in all preferential arrangements (or ordered partitions) of n elements.
 * @author Gregory Morse
 */
public class A240796 extends Sequence1 {

  private final A000670 mOrders = new A000670();
  private final int mLength;
  private final int mRanks;
  private int mN = 0;

  /**
   * Construct the count for a fixed pattern of ranks.
   * @param length number of marked elements
   * @param ranks number of distinct ranks
   */
  protected A240796(final int length, final int ranks) {
    mLength = length;
    mRanks = ranks;
  }

  /** Construct the sequence. */
  public A240796() {
    this(2, 2);
  }

  @Override
  public Z next() {
    if (++mN < mLength) {
      return Z.ZERO;
    }
    // Merge ties, then exclude coincidences among the remaining marked ranks.
    Z sum = Z.ZERO;
    for (int j = 1; j <= mRanks; ++j) {
      sum = sum.signedAdd(((mRanks - j) & 1) == 0, mOrders.a(mN - mLength + j).multiply(Functions.STIRLING1.z(mRanks, j).abs()));
    }
    return sum.multiply(Binomial.binomial(mN, mLength)).divide(Functions.FACTORIAL.z(mRanks));
  }
}
