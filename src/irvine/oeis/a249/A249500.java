package irvine.oeis.a249;

import irvine.oeis.MeanLetterWindows;

/**
 * A249500 Number of length 3+5 0..n arrays with every six consecutive terms having five times some element equal to the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249500 extends MeanLetterWindows {

  /** Construct the sequence. */
  public A249500() {
    super(6, 3);
  }
}
