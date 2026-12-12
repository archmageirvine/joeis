package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A228618
 * @author Gregory Morse
 */
public class A228618 extends AbstractSequence {

  private int mN = -1;

  /** Construct the sequence. */
  public A228618() {
    super(0);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(WordRunCounts.minimum(mN, k));
    }
    return sum;
  }
}
