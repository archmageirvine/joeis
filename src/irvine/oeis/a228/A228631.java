package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A228631 Number of s in {1,...,n}^n having shortest run with the same value of length 5.
 * @author Gregory Morse
 */
public class A228631 extends AbstractSequence {

  private int mN = 4;

  /** Construct the sequence. */
  public A228631() {
    super(5);
  }

  @Override
  public Z next() {
    ++mN;
    return WordRunCounts.minimum(mN, 5).subtract(WordRunCounts.minimum(mN, 6));
  }
}
