package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251458 Number of (n+1) X (7+1) 0..3 arrays with every 2 X 2 subblock summing to a prime.
 * @author Gregory Morse
 */
public class A251458 extends ArraySelector {

  /** Construct the sequence. */
  public A251458() {
    super(1, new BlockSumArray(1, 2, 2, 4, 1, 2, 3, 5, 7, 11), 1, n -> new int[] {n + 1, 8});
  }
}
