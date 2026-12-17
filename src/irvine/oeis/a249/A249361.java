package irvine.oeis.a249;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A249361 Number of length 2+6 0..n arrays with every seven consecutive terms having six times some element equal to the sum of the remaining six.
 * @author Gregory Morse
 */
public class A249361 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A249361() {
    super(7, 1, false);
  }
}
