package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202913 Number of nX5 0..7 arrays with every nonzero element less than or equal to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A202913 extends ArraySelector {

  /** Construct the sequence. */
  public A202913() {
    super(1, new OrderedNeighborArray(7, Rule.ORTHOGONAL), 1, n -> new int[] {n, 5});
  }
}
