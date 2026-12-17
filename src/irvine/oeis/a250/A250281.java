package irvine.oeis.a250;

import irvine.oeis.SignedWindowJoin;
import irvine.oeis.SignedWindowSum.Score;

/**
 * A250281 Number of length 6+1 0..n arrays with the sum of the squares of adjacent differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250281 extends SignedWindowJoin {

  /** Construct the sequence. */
  public A250281() {
    super(6, Score.SQUARE);
  }
}
