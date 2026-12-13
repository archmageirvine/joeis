package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202884 Number of nX3 0..2 arrays with every nonzero element less than or equal to some horizontal or vertical neighbor.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A202884 extends ArraySelector {

  /** Construct the sequence. */
  public A202884() {
    super(1, new OrderedNeighborArray(2, Rule.ORTHOGONAL), 1, n -> new int[] {n, 3});
  }
}
