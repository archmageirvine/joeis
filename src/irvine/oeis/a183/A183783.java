package irvine.oeis.a183;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183783 Half the number of (n+1) X (n+1) 0..2 arrays with no 2 X 2 subblock having sum 4.
 * @author Gregory Morse
 */
public class A183783 extends ArraySelector {

  /** Construct the sequence. */
  public A183783() {
    super(1, new BlockSumArray(1, 2, 2, 3, 2, 0, 1, 2, 3, 5, 6, 7, 8), 1, n -> new int[] {n + 1, n + 1});
  }
}
