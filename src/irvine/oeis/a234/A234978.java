package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234978 Number of (n+1)X(4+1) 0..4 arrays with every 2X2 subblock having the sum of the absolute values of the edge differences equal to 8.
 * @author Gregory Morse
 */
public class A234978 extends ArraySelector {

  /** Construct the sequence. */
  public A234978() {
    super(1, new BlockConstraintArray(1, 1, 1, 5, Rule.EDGE_ABS, false, 8), 1, n -> new int[] {n + 1, 5});
  }
}
