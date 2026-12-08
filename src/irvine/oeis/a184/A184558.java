package irvine.oeis.a184;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A184558 Number of (n+1) X 4 0..2 arrays with no 2 X 2 subblock summing to less than 4.
 * @author Gregory Morse
 */
public class A184558 extends ArraySelector {

  /** Construct the sequence. */
  public A184558() {
    super(1, new BlockSumArray(1, 2, 2, 3, 1, 4, 5, 6, 7, 8), 1, n -> new int[] {n + 1, 4});
  }
}
