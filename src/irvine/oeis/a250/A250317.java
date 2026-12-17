package irvine.oeis.a250;

import irvine.oeis.SignedWindowColumn;
import irvine.oeis.SignedWindowSum.Score;

/**
 * A250317 Number of length n+2 0..5 arrays with the sum of second differences squared multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250317 extends SignedWindowColumn {

  /** Construct the sequence. */
  public A250317() {
    super(5, Score.SECOND_SQUARE);
  }
}
