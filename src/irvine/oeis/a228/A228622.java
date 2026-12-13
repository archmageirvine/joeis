package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A228622 Number of s in {1,...,n}^n having shortest run with the same value of length 3.
 * @author Gregory Morse
 */
public class A228622 extends AbstractSequence {

  private int mN = 2;

  /** Construct the sequence. */
  public A228622() {
    super(3);
  }

  @Override
  public Z next() {
    ++mN;
    return WordRunCounts.minimum(mN, 3).subtract(WordRunCounts.minimum(mN, 4));
  }
}
