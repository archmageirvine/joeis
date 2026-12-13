package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A228630 Number of s in {1,...,n}^n having shortest run with the same value of length 4.
 * @author Gregory Morse
 */
public class A228630 extends AbstractSequence {

  private int mN = 3;

  /** Construct the sequence. */
  public A228630() {
    super(4);
  }

  @Override
  public Z next() {
    ++mN;
    return WordRunCounts.minimum(mN, 4).subtract(WordRunCounts.minimum(mN, 5));
  }
}
