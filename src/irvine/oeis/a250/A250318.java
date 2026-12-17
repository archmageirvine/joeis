package irvine.oeis.a250;

import irvine.oeis.SignedWindowColumn;
import irvine.oeis.SignedWindowSum.Score;

/**
 * A250318 Number of length n+2 0..6 arrays with the sum of second differences squared multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250318 extends SignedWindowColumn {

  /** Construct the sequence. */
  public A250318() {
    super(6, Score.SECOND_SQUARE);
  }
}
