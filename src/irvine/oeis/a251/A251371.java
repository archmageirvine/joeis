package irvine.oeis.a251;

import irvine.oeis.BlockSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251371 Number of (n+1)X(6+1) 0..2 arrays with every 2X2 subblock summing to 1 2 3 4 5 6 or 7.
 * @author Gregory Morse
 */
public class A251371 extends ArraySelector {

  /** Construct the sequence. */
  public A251371() {
    super(1, new BlockSumArray(1, 2, 2, 3, 1, 1, 2, 3, 4, 5, 6, 7), 1, n -> new int[] {n + 1, 7});
  }
}
