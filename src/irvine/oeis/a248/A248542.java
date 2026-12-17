package irvine.oeis.a248;

import irvine.oeis.MeanLetterWindows;

/**
 * A248542 Number of length 5+3 0..n arrays with every four consecutive terms having the sum of some three elements equal to three times the fourth.
 * @author Gregory Morse
 */
public class A248542 extends MeanLetterWindows {

  /** Construct the sequence. */
  public A248542() {
    super(4, 5);
  }
}
