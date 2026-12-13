package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A228633 Number of s in {1,...,n}^n having shortest run with the same value of length 7.
 * @author Gregory Morse
 */
public class A228633 extends AbstractSequence {

  private int mN = 6;

  /** Construct the sequence. */
  public A228633() {
    super(7);
  }

  @Override
  public Z next() {
    ++mN;
    return WordRunCounts.minimum(mN, 7).subtract(WordRunCounts.minimum(mN, 8));
  }
}
