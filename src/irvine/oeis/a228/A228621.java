package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A228621 Number of s in {1,...,n}^n having shortest run with the same value of length 2.
 * @author Gregory Morse
 */
public class A228621 extends AbstractSequence {

  private int mN = 1;

  /** Construct the sequence. */
  public A228621() {
    super(2);
  }

  @Override
  public Z next() {
    ++mN;
    return WordRunCounts.minimum(mN, 2).subtract(WordRunCounts.minimum(mN, 3));
  }
}
