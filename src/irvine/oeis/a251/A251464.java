package irvine.oeis.a251;

import irvine.oeis.MonotonePrimeSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251464 Number of (n+1)X(5+1) 0..2 arrays with every 2X2 subblock summing to a prime and those sums nondecreasing in every row and column.
 * in every row and column.
 * @author Gregory Morse
 */
public class A251464 extends ArraySelector {

  /** Construct the sequence. */
  public A251464() {
    super(1, new MonotonePrimeSumArray(3), 1, n -> new int[] {n + 1, 6});
  }
}
