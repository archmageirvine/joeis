package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252361 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 1 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252361 extends ArraySelector {

  /** Construct the sequence. */
  public A252361() {
    super(1, new SparseLineSumArray(4, 0b1100100101, 0b1100100101, 0b1100100101, 0b1100100101), 1, n -> new int[] {n, n});
  }
}
