package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A228636 Number of s in {1,...,n}^n having shortest run with the same value of length 10.
 * @author Gregory Morse
 */
public class A228636 extends AbstractSequence {

  private int mN = 9;

  /** Construct the sequence. */
  public A228636() {
    super(10);
  }

  @Override
  public Z next() {
    ++mN;
    return WordRunCounts.minimum(mN, 10).subtract(WordRunCounts.minimum(mN, 11));
  }
}
