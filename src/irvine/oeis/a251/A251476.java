package irvine.oeis.a251;

import irvine.oeis.MonotonePrimeSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251476 Number of (n+1)X(2+1) 0..3 arrays with every 2X2 subblock summing to a prime and those sums nondecreasing in every row and column.
 * in every row and column.
 * @author Gregory Morse
 */
public class A251476 extends ArraySelector {

  /** Construct the sequence. */
  public A251476() {
    super(1, new MonotonePrimeSumArray(4), 1, n -> new int[] {n + 1, 3});
  }
}
