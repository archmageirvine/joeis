package irvine.oeis.a249;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A249321 Number of length 2+6 0..n arrays with no seven consecutive terms having six times any element equal to the sum of the remaining six.
 * @author Gregory Morse
 */
public class A249321 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A249321() {
    super(7, 1, true);
  }
}
