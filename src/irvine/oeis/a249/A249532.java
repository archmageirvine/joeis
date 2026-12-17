package irvine.oeis.a249;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A249532 Number of length 2+5 0..n arrays with no six consecutive terms having five times any element equal to the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249532 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A249532() {
    super(6, 1, true);
  }
}
