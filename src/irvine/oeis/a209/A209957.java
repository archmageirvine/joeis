package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209957 Number of (n+1)X6 0..2 arrays with every 2X2 subblock having one, three or four distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209957 extends ArraySelector {

  /** Construct the sequence. */
  public A209957() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.DISTINCT_EDGE_DIFFERENCES, false, 1, 3, 4), 1, n -> new int[] {n + 1, 6});
  }
}
