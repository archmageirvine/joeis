package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A228619
 * @author Gregory Morse
 */
public class A228619 extends AbstractSequence {

  private int mN = -1;

  /** Construct the sequence. */
  public A228619() {
    super(0);
  }

  @Override
  public Z next() {
    ++mN;
    return WordRunCounts.minimum(mN, 1).subtract(WordRunCounts.minimum(mN, 2));
  }
}
