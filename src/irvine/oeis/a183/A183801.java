package irvine.oeis.a183;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183801 1/4 the number of (n+1)X9 0..3 arrays with no 2X2 subblock having sum 6.
 * @author Gregory Morse
 */
public class A183801 extends ArraySelector {

  /** Construct the sequence. */
  public A183801() {
    super(1, new BlockSumArray(1, 2, 2, 4, 4, 0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12), 1, n -> new int[] {n + 1, 9});
  }
}
