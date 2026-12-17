package irvine.oeis.a255;

import irvine.oeis.array.SparseLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A255775 Number of (n+2)X(n+2) 0..1 arrays with no 3x3 subblock diagonal sum 1 and no antidiagonal sum 1 and no row sum 0 and no column sum 0.
 * @author Gregory Morse
 */
public class A255775 extends ArraySelector {

  /** Construct the sequence. */
  public A255775() {
    super(1, new SparseLineSumArray(2, 0b1110, 0b1110, 0b1101, 0b1101), 1, n -> new int[] {n, n});
  }
}
