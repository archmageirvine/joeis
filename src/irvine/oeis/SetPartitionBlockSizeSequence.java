package irvine.oeis;

import java.util.function.IntUnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Sum of the sizes of blocks with a specified largest element in set partitions.
 * @author Gregory Morse
 */
public class SetPartitionBlockSizeSequence extends AbstractSequence {

  private final IntUnaryOperator mPopulation;
  private final IntUnaryOperator mLargest;
  private int mN;

  /**
   * Construct a slice of the block-size triangle.
   * @param offset first sequence index
   * @param population size of the ground set as a function of the index
   * @param largest largest element of the block as a function of the index
   */
  protected SetPartitionBlockSizeSequence(final int offset, final IntUnaryOperator population, final IntUnaryOperator largest) {
    super(offset);
    mPopulation = population;
    mLargest = largest;
    mN = offset - 1;
  }

  /**
   * Sum the sizes of blocks with largest element k in partitions of {1,...,n}.
   * @param n size of the ground set
   * @param k largest element of the block
   * @return the size sum
   */
  public static Z sizeSum(final int n, final int k) {
    if (k < 1 || k > n) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    Z choose = Z.ONE;
    for (int j = 0; j < k; ++j) {
      // Select j out of the k-1 elements smaller than k, then partition independently.
      sum = sum.add(choose.multiply(Functions.BELL.z(n - j - 1)).multiply(j + 1L));
      choose = choose.multiply(k - 1L - j).divide(j + 1L);
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    return sizeSum(mPopulation.applyAsInt(mN), mLargest.applyAsInt(mN));
  }
}
