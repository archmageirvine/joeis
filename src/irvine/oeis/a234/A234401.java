package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234401 Number of (n+1)X(2+1) 0..6 arrays with every 2X2 subblock having the sum of the absolute values of the edge differences equal to 12.
 * @author Gregory Morse
 */
public class A234401 extends ArraySelector {

  /** Construct the sequence. */
  public A234401() {
    super(1, new BlockConstraintArray(1, 1, 1, 7, Rule.EDGE_ABS, false, 12), 1, n -> new int[] {n + 1, 3});
  }
}
