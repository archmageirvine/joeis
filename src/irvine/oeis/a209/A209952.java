package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209952 Number of (n+1) X (n+1) 0..2 arrays with every 2 X 2 subblock having one, three or four distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209952 extends ArraySelector {

  /** Construct the sequence. */
  public A209952() {
    super(1, new BlockConstraintArray(1, 2, 2, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, true, 1, 3, 4), 1, n -> new int[] {n + 1, n + 1});
  }
}
