package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252677 Number of (n+2)X(6+2) 0..3 arrays with every 3X3 subblock row and diagonal sum equal to 0 2 5 6 or 7 and every 3X3 column and antidiagonal sum not equal to 0 2 5 6 or 7.
 * @author Gregory Morse
 */
public class A252677 extends ArraySelector {

  /** Construct the sequence. */
  public A252677() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 4, 0b11100101, 0b1100011010, 0b11100101, 0b1100011010), 1, n -> new int[] {n + 2, 8});
  }
}
