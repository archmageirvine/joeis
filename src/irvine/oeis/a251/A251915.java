package irvine.oeis.a251;

import irvine.oeis.array.SparseLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251915 Number of (n+2)X(n+2) 0..3 arrays with every 3X3 subblock row and column sum 2 4 5 or 7 and every diagonal and antidiagonal sum not 2 4 5 or 7.
 * @author Gregory Morse
 */
public class A251915 extends ArraySelector {

  /** Construct the sequence. */
  public A251915() {
    super(1, new SparseLineSumArray(4, 0b10110100, 0b10110100, 0b1101001011, 0b1101001011), 1, n -> new int[] {n, n});
  }
}
