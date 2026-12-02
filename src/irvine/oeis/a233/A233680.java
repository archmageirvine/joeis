package irvine.oeis.a233;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233680 Number of (n+1) X (6+1) 0..3 arrays with every 2 X 2 subblock having the sum of the squares of the edge differences equal to 6.
 * @author Gregory Morse
 */
public class A233680 extends ArraySelector {

  /** Construct the sequence. */
  public A233680() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.EDGE_SQUARE, false, 6), 1, n -> new int[] {n + 1, 7});
  }
}
