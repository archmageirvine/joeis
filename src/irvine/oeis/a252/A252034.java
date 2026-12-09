package irvine.oeis.a252;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252034 Number of (n+2)X(2+2) 0..4 arrays with every 3X3 subblock row and column sum nonprime and every diagonal and antidiagonal sum prime.
 * @author Gregory Morse
 */
public class A252034 extends ArraySelector {

  /** Construct the sequence. */
  public A252034() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 5, 0b1011101010011, 0b1011101010011, 0b100010101100, 0b100010101100), 1, n -> new int[] {n + 2, 4});
  }
}
