package irvine.oeis.a255;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A255791 Number of (n+2)X(7+2) 0..1 arrays with no 3x3 subblock diagonal sum 2 and no antidiagonal sum 2 and no row sum 0 and no column sum 0.
 * @author Gregory Morse
 */
public class A255791 extends ArraySelector {

  /** Construct the sequence. */
  public A255791() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 2, 0b1110, 0b1110, 0b1011, 0b1011), 1, n -> new int[] {n + 2, 9});
  }
}
