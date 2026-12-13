package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203062 Number of nX4 0..6 arrays with every nonzero element less than or equal to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A203062 extends ArraySelector {

  /** Construct the sequence. */
  public A203062() {
    super(1, new OrderedNeighborArray(6, Rule.ORTHOGONAL), 1, n -> new int[] {n, 4});
  }
}
