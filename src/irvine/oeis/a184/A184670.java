package irvine.oeis.a184;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A184670 Number of (n+1)X7 0..3 arrays with no 2X2 subblock summing to less than 6.
 * @author Gregory Morse
 */
public class A184670 extends ArraySelector {

  /** Construct the sequence. */
  public A184670() {
    super(1, new BlockSumArray(1, 2, 2, 4, 1, 6, 7, 8, 9, 10, 11, 12), 1, n -> new int[] {n + 1, 7});
  }
}
