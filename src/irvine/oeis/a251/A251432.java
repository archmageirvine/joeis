package irvine.oeis.a251;

import irvine.oeis.SignedWindowJoin;
import irvine.oeis.SignedWindowSum.Score;

/**
 * A251432 Number of length 5+2 0..n arrays with the sum of the maximum minus twice the median plus the minimum of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A251432 extends SignedWindowJoin {

  /** Construct the sequence. */
  public A251432() {
    super(5, Score.DEVIATION);
  }
}
