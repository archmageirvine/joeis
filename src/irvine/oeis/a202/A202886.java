package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202886 Number of nX5 0..2 arrays with every nonzero element less than or equal to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A202886 extends ArraySelector {

  /** Construct the sequence. */
  public A202886() {
    super(1, new OrderedNeighborArray(2, Rule.ORTHOGONAL), 1, n -> new int[] {n, 5});
  }
}
