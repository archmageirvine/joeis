package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251506 Number of (n+1)X(7+1) 0..3 arrays with every 2X2 subblock summing to 3 4 5 6 7 8 or 9.
 * @author Gregory Morse
 */
public class A251506 extends ArraySelector {

  /** Construct the sequence. */
  public A251506() {
    super(1, new BlockSumArray(1, 2, 2, 4, 1, 3, 4, 5, 6, 7, 8, 9), 1, n -> new int[] {n + 1, 8});
  }
}
