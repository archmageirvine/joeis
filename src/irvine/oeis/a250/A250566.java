package irvine.oeis.a250;

import irvine.oeis.SignedWindowJoin;
import irvine.oeis.SignedWindowSum.Score;

/**
 * A250566 Number of length 7+2 0..n arrays with the sum of second differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250566 extends SignedWindowJoin {

  /** Construct the sequence. */
  public A250566() {
    super(7, Score.SECOND);
  }
}
