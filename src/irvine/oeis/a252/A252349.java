package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252349 Number of (n+2)X(5+2) 0..3 arrays with every 3X3 subblock row and column sum not equal to 0 3 5 6 or 8 and every 3X3 diagonal and antidiagonal sum equal to 0 3 5 6 or 8.
 * @author Gregory Morse
 */
public class A252349 extends ArraySelector {

  /** Construct the sequence. */
  public A252349() {
    super(1, new LocalLineSumArray(1, 1, 1, 4, 0b1010010110, 0b1010010110, 0b101101001, 0b101101001), 1, n -> new int[] {n + 2, 7});
  }
}
