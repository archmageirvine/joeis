package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251496 Number of (n+1)X(5+1) 0..3 arrays with every 2X2 subblock summing to 4 5 6 7 or 8.
 * @author Gregory Morse
 */
public class A251496 extends ArraySelector {

  /** Construct the sequence. */
  public A251496() {
    super(1, new BlockSumArray(1, 2, 2, 4, 1, 4, 5, 6, 7, 8), 1, n -> new int[] {n + 1, 6});
  }
}
