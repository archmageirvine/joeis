package irvine.oeis.a255;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A255782 Number of (n+2)X(7+2) 0..1 arrays with no 3x3 subblock diagonal sum 1 and no antidiagonal sum 1 and no row sum 0 and no column sum 0.
 * @author Gregory Morse
 */
public class A255782 extends ArraySelector {

  /** Construct the sequence. */
  public A255782() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 2, 0b1110, 0b1110, 0b1101, 0b1101), 1, n -> new int[] {n + 2, 9});
  }
}
