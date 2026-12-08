package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251372 Number of (n+1) X (7+1) 0..2 arrays with every 2 X 2 subblock summing to 1 2 3 4 5 6 or 7.
 * @author Gregory Morse
 */
public class A251372 extends ArraySelector {

  /** Construct the sequence. */
  public A251372() {
    super(1, new BlockSumArray(1, 2, 2, 3, 1, 1, 2, 3, 4, 5, 6, 7), 1, n -> new int[] {n + 1, 8});
  }
}
