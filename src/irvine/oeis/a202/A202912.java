package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202912 Number of nX4 0..7 arrays with every nonzero element less than or equal to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A202912 extends ArraySelector {

  /** Construct the sequence. */
  public A202912() {
    super(1, new OrderedNeighborArray(7, Rule.ORTHOGONAL), 1, n -> new int[] {n, 4});
  }
}
