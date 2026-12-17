package irvine.oeis.a249;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A249199 Number of length 2+6 0..n arrays with no seven consecutive terms having four times the sum of any three elements equal to three times the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249199 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A249199() {
    super(7, 3, true);
  }
}
