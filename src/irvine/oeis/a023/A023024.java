package irvine.oeis.a023;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a008.A008284;

/**
 * A023024 Number of partitions of n into 4 unordered relatively prime parts.
 * @author Sean A. Irvine
 */
public class A023024 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A023024(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A023024() {
    super(4);
  }

  private final A008284 mPartitions = new A008284();
  private int mN = parts() - 1;

  protected int parts() {
    return 4;
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN / parts(); ++k) {
      if (mN % k == 0) {
        final int mu = Functions.MOBIUS.i(k);
        if (mu != 0) {
          sum = sum.signedAdd(mu > 0, mPartitions.get((long) mN / k, (long) parts()));
        }
      }
    }
    return sum;
  }
}
