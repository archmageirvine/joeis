package irvine.oeis.a249;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A249173 Number of length 2+6 0..n arrays with every seven consecutive terms having four times the sum of some three elements equal to three times the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249173 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A249173() {
    super(7, 3, false);
  }
}
