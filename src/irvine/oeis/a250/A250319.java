package irvine.oeis.a250;

import irvine.oeis.SignedWindowColumn;
import irvine.oeis.SignedWindowSum.Score;

/**
 * A250319 Number of length n+2 0..7 arrays with the sum of second differences squared multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250319 extends SignedWindowColumn {

  /** Construct the sequence. */
  public A250319() {
    super(7, Score.SECOND_SQUARE);
  }
}
