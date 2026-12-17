package irvine.oeis.a250;

import irvine.oeis.SignedWindowJoin;
import irvine.oeis.SignedWindowSum.Score;

/**
 * A250565 Number of length 6+2 0..n arrays with the sum of second differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250565 extends SignedWindowJoin {

  /** Construct the sequence. */
  public A250565() {
    super(6, Score.SECOND);
  }
}
