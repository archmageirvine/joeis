package irvine.oeis.a249;

import irvine.oeis.MeanLetterWindows;

/**
 * A249659 Number of length 3+4 0..n arrays with every five consecutive terms having four times some element equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249659 extends MeanLetterWindows {

  /** Construct the sequence. */
  public A249659() {
    super(5, 3);
  }
}
