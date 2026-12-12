package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233725 Number of (n+1)X(n+1) 0..3 arrays with every 2X2 subblock having the sum of the absolute values of the edge differences equal to 6 and no adjacent elements equal.
 * @author Gregory Morse
 */
public class A233725 extends ArraySelector {

  /** Construct the sequence. */
  public A233725() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.EDGE_ABS, true, 6), 1, n -> new int[] {n + 1, n + 1});
  }
}
