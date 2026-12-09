package irvine.oeis.a251;

import irvine.oeis.MonotonePrimeSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251460 Number of (n+1) X (1+1) 0..2 arrays with every 2 X 2 subblock summing to a prime and those sums nondecreasing in every row and column.
 * nondecreasing in every row and column.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A251460 extends ArraySelector {

  /** Construct the sequence. */
  public A251460() {
    super(1, new MonotonePrimeSumArray(3), 1, n -> new int[] {n + 1, 2});
  }
}
