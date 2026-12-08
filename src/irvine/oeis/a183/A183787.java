package irvine.oeis.a183;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183787 Half the number of (n+1)X5 0..2 arrays with no 2X2 subblock having sum 4.
 * @author Gregory Morse
 */
public class A183787 extends ArraySelector {

  /** Construct the sequence. */
  public A183787() {
    super(1, new BlockSumArray(1, 2, 2, 3, 2, 0, 1, 2, 3, 5, 6, 7, 8), 1, n -> new int[] {n + 1, 5});
  }
}
