package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251202 Number of (n+1)X(n+1) 0..2 arrays with every 2X2 subblock summing to a nonzero multiple of 2.
 * @author Gregory Morse
 */
public class A251202 extends ArraySelector {

  /** Construct the sequence. */
  public A251202() {
    super(1, new BlockSumArray(1, 2, 2, 3, 1, 2, 4, 6, 8), 1, n -> new int[] {n + 1, n + 1});
  }
}
