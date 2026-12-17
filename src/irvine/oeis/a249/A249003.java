package irvine.oeis.a249;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A249003 Number of length 2+4 0..n arrays with no five consecutive terms having two times the sum of any three elements equal to three times the sum of the remaining two.
 * @author Gregory Morse
 */
public class A249003 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A249003() {
    super(5, 3, true);
  }
}
