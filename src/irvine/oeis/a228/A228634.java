package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A228634 Number of s in {1,...,n}^n having shortest run with the same value of length 8.
 * @author Gregory Morse
 */
public class A228634 extends AbstractSequence {

  private int mN = 7;

  /** Construct the sequence. */
  public A228634() {
    super(8);
  }

  @Override
  public Z next() {
    ++mN;
    return WordRunCounts.minimum(mN, 8).subtract(WordRunCounts.minimum(mN, 9));
  }
}
