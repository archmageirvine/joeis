package irvine.oeis.a251;

import irvine.oeis.BlockSumProfileArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251365 Number of (n+1)X(n+1) 0..2 arrays with every 2X2 subblock summing to 1 2 3 4 5 6 or 7.
 * @author Gregory Morse
 */
public class A251365 extends ArraySelector {

  /** Construct the sequence. */
  public A251365() {
    super(1, new BlockSumProfileArray(3, 1, 2, 3, 4, 5, 6, 7), 1, n -> new int[] {n + 1, n + 1});
  }
}
