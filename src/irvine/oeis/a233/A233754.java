package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233754 Number of (n+1)X(6+1) 0..5 arrays with every 2X2 subblock having the sum of the absolute values of the edge differences equal to 10.
 * @author Gregory Morse
 */
public class A233754 extends ArraySelector {

  /** Construct the sequence. */
  public A233754() {
    super(1, new BlockConstraintArray(1, 1, 1, 6, Rule.EDGE_ABS, false, 10), 1, n -> new int[] {n + 1, 7});
  }
}
