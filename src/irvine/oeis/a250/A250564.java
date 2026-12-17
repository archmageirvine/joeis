package irvine.oeis.a250;

import irvine.oeis.SignedWindowJoin;
import irvine.oeis.SignedWindowSum.Score;

/**
 * A250564 Number of length 5+2 0..n arrays with the sum of second differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250564 extends SignedWindowJoin {

  /** Construct the sequence. */
  public A250564() {
    super(5, Score.SECOND);
  }
}
