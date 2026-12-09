package irvine.oeis.a254;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254977 Number of (n+2)X(7+2) 0..1 arrays with no 3x3 subblock diagonal sum 0 or 1 and no antidiagonal sum 0 or 1 and no row sum 0 and no column sum 0.
 * @author Gregory Morse
 */
public class A254977 extends ArraySelector {

  /** Construct the sequence. */
  public A254977() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 2, 0b1110, 0b1110, 0b1100, 0b1100), 1, n -> new int[] {n + 2, 9});
  }
}
