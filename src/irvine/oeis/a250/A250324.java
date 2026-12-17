package irvine.oeis.a250;

import irvine.oeis.SignedWindowJoin;
import irvine.oeis.SignedWindowSum.Score;

/**
 * A250324 Number of length 5+2 0..n arrays with the sum of second differences squared multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250324 extends SignedWindowJoin {

  /** Construct the sequence. */
  public A250324() {
    super(5, Score.SECOND_SQUARE);
  }
}
