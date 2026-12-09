package irvine.oeis.a256;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A256028 Number of (n+2)X(7+2) 0..1 arrays with no 3x3 subblock diagonal sum 0 or 1 and no antidiagonal sum 0 or 1 and no row sum 1 and no column sum 1.
 * @author Gregory Morse
 */
public class A256028 extends ArraySelector {

  /** Construct the sequence. */
  public A256028() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 2, 0b1101, 0b1101, 0b1100, 0b1100), 1, n -> new int[] {n + 2, 9});
  }
}
