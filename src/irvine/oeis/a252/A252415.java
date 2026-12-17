package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252415 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and column sum not equal to 0 2 5 6 or 7 and every 3X3 diagonal and antidiagonal sum equal to 0 2 5 6 or 7.
 * @author Gregory Morse
 */
public class A252415 extends ArraySelector {

  /** Construct the sequence. */
  public A252415() {
    super(1, new SparseLineSumArray(4, 0b1100011010, 0b1100011010, 0b11100101, 0b11100101), 1, n -> new int[] {n, n});
  }
}
