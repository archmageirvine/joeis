package irvine.oeis.a184;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A184664 Number of (n+1)X(n+1) 0..3 arrays with no 2X2 subblock summing to less than 6.
 * @author Gregory Morse
 */
public class A184664 extends ArraySelector {

  /** Construct the sequence. */
  public A184664() {
    super(1, new BlockSumArray(1, 2, 2, 4, 1, 6, 7, 8, 9, 10, 11, 12), 1, n -> new int[] {n + 1, n + 1});
  }
}
