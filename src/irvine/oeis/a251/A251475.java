package irvine.oeis.a251;

import irvine.oeis.MonotonePrimeSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251475 Number of (n+1)X(1+1) 0..3 arrays with every 2X2 subblock summing to a prime and those sums nondecreasing in every row and column.
 * in every row and column.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A251475 extends ArraySelector {

  /** Construct the sequence. */
  public A251475() {
    super(1, new MonotonePrimeSumArray(4), 1, n -> new int[] {n + 1, 2});
  }
}
