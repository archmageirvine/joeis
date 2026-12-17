package irvine.oeis.a209;

import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.array.QuarterBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209734 1/4 the number of (n+1) X 7 0..3 arrays with every 2 X 2 subblock having distinct edge sums.
 * @author Gregory Morse
 */
public class A209734 extends ArraySelector {

  /** Construct the sequence. */
  public A209734() {
    super(1, new QuarterBlockArray(4, Rule.DISTINCT_EDGE_SUMS, 4), 1, n -> new int[] {n + 1, 7});
  }
}
