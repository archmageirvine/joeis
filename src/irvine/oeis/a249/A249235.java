package irvine.oeis.a249;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A249235 Number of length 2+5 0..n arrays with no six consecutive terms having two times the sum of any two elements equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249235 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A249235() {
    super(6, 2, true);
  }
}
