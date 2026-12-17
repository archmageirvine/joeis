package irvine.oeis.a248;

import irvine.oeis.MeanLetterWindows;

/**
 * A248440 Number of length 7+2 0..n arrays with every three consecutive terms having the sum of some two elements equal to twice the third.
 * @author Gregory Morse
 */
public class A248440 extends MeanLetterWindows {

  /** Construct the sequence. */
  public A248440() {
    super(3, 7);
  }
}
