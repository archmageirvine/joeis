package irvine.oeis.a250;

import irvine.oeis.SignedWindowJoin;
import irvine.oeis.SignedWindowSum.Score;

/**
 * A250325 Number of length 6+2 0..n arrays with the sum of second differences squared multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250325 extends SignedWindowJoin {

  /** Construct the sequence. */
  public A250325() {
    super(6, Score.SECOND_SQUARE);
  }
}
