package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251513 Number of (n+1)X(6+1) 0..4 arrays with every 2X2 subblock summing to a prime.
 * @author Gregory Morse
 */
public class A251513 extends ArraySelector {

  /** Construct the sequence. */
  public A251513() {
    super(1, new BlockSumArray(1, 2, 2, 5, 1, 2, 3, 5, 7, 11, 13), 1, n -> new int[] {n + 1, 7});
  }
}
