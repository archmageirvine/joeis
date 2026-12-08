package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251389 Number of (n+1)X(7+1) 0..2 arrays with every 2X2 subblock summing to 2 3 4 5 or 6.
 * @author Gregory Morse
 */
public class A251389 extends ArraySelector {

  /** Construct the sequence. */
  public A251389() {
    super(1, new BlockSumArray(1, 2, 2, 3, 1, 2, 3, 4, 5, 6), 1, n -> new int[] {n + 1, 8});
  }
}
