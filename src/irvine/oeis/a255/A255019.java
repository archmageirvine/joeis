package irvine.oeis.a255;

import irvine.oeis.array.SparseLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A255019 Number of (n+2)X(n+2) 0..1 arrays with no 3x3 subblock diagonal sum 0 or 1 and no antidiagonal sum 0 or 1 and no row sum 0 or 1 and no column sum 0 or 1.
 * @author Gregory Morse
 */
public class A255019 extends ArraySelector {

  /** Construct the sequence. */
  public A255019() {
    super(1, new SparseLineSumArray(2, 0b1100, 0b1100, 0b1100, 0b1100), 1, n -> new int[] {n, n});
  }
}
