package irvine.oeis.a250;

import irvine.oeis.SignedWindowJoin;
import irvine.oeis.SignedWindowSum.Score;

/**
 * A250323 Number of length 4+2 0..n arrays with the sum of second differences squared multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250323 extends SignedWindowJoin {

  /** Construct the sequence. */
  public A250323() {
    super(4, Score.SECOND_SQUARE);
  }
}
