package irvine.oeis.a250;

import irvine.oeis.SignedWindowJoin;
import irvine.oeis.SignedWindowSum.Score;

/**
 * A250326 Number of length 7+2 0..n arrays with the sum of second differences squared multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250326 extends SignedWindowJoin {

  /** Construct the sequence. */
  public A250326() {
    super(7, Score.SECOND_SQUARE);
  }
}
