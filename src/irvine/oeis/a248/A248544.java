package irvine.oeis.a248;

import irvine.oeis.MeanLetterWindows;

/**
 * A248544 Number of length 7+3 0..n arrays with every four consecutive terms having the sum of some three elements equal to three times the fourth.
 * @author Gregory Morse
 */
public class A248544 extends MeanLetterWindows {

  /** Construct the sequence. */
  public A248544() {
    super(4, 7);
  }
}
