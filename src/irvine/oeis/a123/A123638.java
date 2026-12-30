package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A123638
 * @author Gregory Morse
 */
public class A123638 extends Sequence1 {

  private final boolean mOdd;
  private int mN = 0;

  protected A123638(final boolean odd) {
    mOdd = odd;
  }

  /** Construct the sequence. */
  public A123638() {
    this(true);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int m = 1; m <= mN; ++m) {
      sum = sum.add(A123685.count(mN, m, mOdd));
    }
    return sum;
  }
}
