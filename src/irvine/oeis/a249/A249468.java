package irvine.oeis.a249;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A249468 Number of length 2+4 0..n arrays with no five consecutive terms having four times any element equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249468 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A249468() {
    super(5, 1, true);
  }
}
