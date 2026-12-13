package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A228635 Number of s in {1,...,n}^n having shortest run with the same value of length 9.
 * @author Gregory Morse
 */
public class A228635 extends AbstractSequence {

  private int mN = 8;

  /** Construct the sequence. */
  public A228635() {
    super(9);
  }

  @Override
  public Z next() {
    ++mN;
    return WordRunCounts.minimum(mN, 9).subtract(WordRunCounts.minimum(mN, 10));
  }
}
