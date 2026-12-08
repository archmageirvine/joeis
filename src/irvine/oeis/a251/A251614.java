package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251614 Number of (n+1)X(4+1) 0..6 arrays with every 2X2 subblock summing to a prime.
 * @author Gregory Morse
 */
public class A251614 extends ArraySelector {

  /** Construct the sequence. */
  public A251614() {
    super(1, new BlockSumArray(1, 2, 2, 7, 1, 2, 3, 5, 7, 11, 13, 17, 19, 23), 1, n -> new int[] {n + 1, 5});
  }
}
