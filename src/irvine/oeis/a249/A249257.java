package irvine.oeis.a249;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A249257 Number of length 2+6 0..n arrays with every seven consecutive terms having five times the sum of some two elements equal to two times the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249257 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A249257() {
    super(7, 2, false);
  }
}
