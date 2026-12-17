package irvine.oeis.a252;

import irvine.oeis.array.SparseLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252270 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and column sum not equal to 2 3 4 6 or 7 and every 3X3 diagonal and antidiagonal sum equal to 2 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252270 extends ArraySelector {

  /** Construct the sequence. */
  public A252270() {
    super(1, new SparseLineSumArray(4, 0b1100100011, 0b1100100011, 0b11011100, 0b11011100), 1, n -> new int[] {n, n});
  }
}
