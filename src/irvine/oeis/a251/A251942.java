package irvine.oeis.a251;

import irvine.oeis.array.SparseLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251942 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and column sum prime and every diagonal and antidiagonal sum nonprime.
 * @author Gregory Morse
 */
public class A251942 extends ArraySelector {

  /** Construct the sequence. */
  public A251942() {
    super(1, new SparseLineSumArray(4, 0b10101100, 0b10101100, 0b1101010011, 0b1101010011), 1, n -> new int[] {n, n});
  }
}
