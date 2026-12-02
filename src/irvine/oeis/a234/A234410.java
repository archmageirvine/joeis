package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234410 Number of (n+1) X (5+1) 0..6 arrays with every 2 X 2 subblock having the sum of the absolute values of the edge differences equal to 12 and no adjacent elements equal.
 * @author Gregory Morse
 */
public class A234410 extends ArraySelector {

  /** Construct the sequence. */
  public A234410() {
    super(1, new BlockConstraintArray(1, 1, 1, 7, Rule.EDGE_ABS, true, 12), 1, n -> new int[] {n + 1, 6});
  }
}
