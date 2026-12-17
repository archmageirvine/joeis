package irvine.oeis.a249;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A249499 Number of length 2+5 0..n arrays with every six consecutive terms having five times some element equal to the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249499 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A249499() {
    super(6, 1, false);
  }
}
