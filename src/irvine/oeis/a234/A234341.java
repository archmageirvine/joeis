package irvine.oeis.a234;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234341 Number of (n+1)X(4+1) 0..7 arrays with every 2X2 subblock having the sum of the absolute values of the edge differences equal to 14.
 * @author Gregory Morse
 */
public class A234341 extends ArraySelector {

  /** Construct the sequence. */
  public A234341() {
    super(1, new BlockConstraintArray(1, 1, 1, 8, Rule.EDGE_ABS, false, 14), 1, n -> new int[] {n + 1, 5});
  }
}
