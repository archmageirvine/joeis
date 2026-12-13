package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A228632
 * @author Gregory Morse
 */
public class A228632 extends AbstractSequence {

  private int mN = 5;

  /** Construct the sequence. */
  public A228632() {
    super(6);
  }

  @Override
  public Z next() {
    ++mN;
    return WordRunCounts.minimum(mN, 6).subtract(WordRunCounts.minimum(mN, 7));
  }
}
