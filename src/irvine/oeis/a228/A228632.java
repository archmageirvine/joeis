package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A228632 Number of s in {1,...,n}^n having shortest run with the same value of length 6.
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
