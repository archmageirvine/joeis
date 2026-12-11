package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233920 Number of (n+1)X(n+1) 0..4 arrays with every 2X2 subblock having the sum of the absolute values of the edge differences equal to 8 and no adjacent elements equal.
 * @author Gregory Morse
 */
public class A233920 extends ArraySelector {

  /** Construct the sequence. */
  public A233920() {
    super(1, new BlockConstraintArray(1, 1, 1, 5, Rule.EDGE_ABS, true, 8), 1, n -> new int[] {n + 1, n + 1});
  }
}
