package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251379 Number of (n+1)X(6+1) 0..3 arrays with every 2X2 subblock summing to 5 6 or 7.
 * @author Gregory Morse
 */
public class A251379 extends ArraySelector {

  /** Construct the sequence. */
  public A251379() {
    super(1, new BlockSumArray(1, 2, 2, 4, 1, 5, 6, 7), 1, n -> new int[] {n + 1, 7});
  }
}
