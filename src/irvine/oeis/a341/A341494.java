package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A341494 Number of partitions of n into an even number of parts such that the set of even parts has only one element.
 * @author Gregory Morse
 */
public class A341494 extends Sequence0 {

  private final int mParity;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param parity parity of the number of parts
   */
  protected A341494(final int parity) {
    mParity = parity;
  }

  /** Construct the sequence. */
  public A341494() {
    this(0);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    // The number of odd parts has the same parity as the total weight.
    for (int k = 2; k <= mN; k += 2) {
      for (int j = mN - (((mN ^ mParity) & 1) == 1 ? k : 2 * k); j >= 0; j -= 2 * k) {
        sum = sum.add(Functions.DISTINCT_PARTITIONS.z(j));
      }
    }
    return sum;
  }
}
