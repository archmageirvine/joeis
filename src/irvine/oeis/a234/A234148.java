package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234148 Number of (n+1)X(3+1) 0..5 arrays with every 2X2 subblock having the sum of the absolute values of the edge differences equal to 10 and no adjacent elements equal.
 * @author Gregory Morse
 */
public class A234148 extends ArraySelector {

  /** Construct the sequence. */
  public A234148() {
    super(1, new BlockConstraintArray(1, 1, 1, 6, Rule.EDGE_ABS, true, 10), 1, n -> new int[] {n + 1, 4});
  }
}
