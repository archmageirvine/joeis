package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251516 Number of (n+1)X(n+1) 0..3 arrays with every 2X2 subblock summing to 2 3 4 5 6 7 8 9 or 10.
 * @author Gregory Morse
 */
public class A251516 extends ArraySelector {

  /** Construct the sequence. */
  public A251516() {
    super(1, new BlockSumArray(1, 2, 2, 4, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10), 1, n -> new int[] {n + 1, n + 1});
  }
}
