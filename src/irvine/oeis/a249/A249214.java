package irvine.oeis.a249;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A249214 Number of length 2+6 0..n arrays with no seven consecutive terms having five times the sum of any two elements equal to two times the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249214 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A249214() {
    super(7, 2, true);
  }
}
