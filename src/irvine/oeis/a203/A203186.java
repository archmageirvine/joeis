package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203186 Number of n X 3 0..4 arrays with every nonzero element less than or equal to some horizontal or vertical neighbor.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203186 extends ArraySelector {

  /** Construct the sequence. */
  public A203186() {
    super(1, new OrderedNeighborArray(4, Rule.ORTHOGONAL), 1, n -> new int[] {n, 3});
  }
}
