package irvine.oeis.a249;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A249087 Number of length 2+5 0..n arrays with every six consecutive terms having two times the sum of some two elements equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249087 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A249087() {
    super(6, 2, false);
  }
}
