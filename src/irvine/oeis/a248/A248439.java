package irvine.oeis.a248;

import irvine.oeis.MeanLetterWindows;

/**
 * A248439 Number of length 6+2 0..n arrays with every three consecutive terms having the sum of some two elements equal to twice the third.
 * @author Gregory Morse
 */
public class A248439 extends MeanLetterWindows {

  /** Construct the sequence. */
  public A248439() {
    super(3, 6);
  }
}
