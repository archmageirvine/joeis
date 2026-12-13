package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251850 Number of (n+2)X(5+2) 0..3 arrays with every row, column, diagonal or antidiagonal in each 3X3 subblock summing to a prime.
 * @author Gregory Morse
 */
public class A251850 extends ArraySelector {

  /** Construct the sequence. */
  public A251850() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0xac, 0xac, 0xac, 0xac), 3, 3, n -> new int[] {n + 2, 7}, true);
  }
}
