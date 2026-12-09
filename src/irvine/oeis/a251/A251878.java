package irvine.oeis.a251;

import irvine.oeis.SparseLocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251878 Number of (n+2) X (1+2) 0..4 arrays with every 3 X 3 subblock row and column sum prime and every diagonal and antidiagonal sum nonprime.
 * @author Gregory Morse
 */
public class A251878 extends ArraySelector {

  /** Construct the sequence. */
  public A251878() {
    super(1, new SparseLocalLineSumArray(1, 1, 1, 5, 0b100010101100, 0b100010101100, 0b1011101010011, 0b1011101010011), 1, n -> new int[] {n + 2, 3});
  }
}
