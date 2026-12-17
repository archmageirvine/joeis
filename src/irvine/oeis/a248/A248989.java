package irvine.oeis.a248;

import irvine.oeis.OverlappingMeanWindows;

/**
 * A248989 Number of length 2+4 0..n arrays with every five consecutive terms having two times the sum of some three elements equal to three times the sum of the remaining two.
 * @author Gregory Morse
 */
public class A248989 extends OverlappingMeanWindows {

  /** Construct the sequence. */
  public A248989() {
    super(5, 3, false);
  }
}
