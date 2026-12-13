package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203183 Number of n X n 0..4 arrays with every nonzero element less than or equal to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A203183 extends ArraySelector {

  /** Construct the sequence. */
  public A203183() {
    super(1, new OrderedNeighborArray(4, Rule.ORTHOGONAL), 1, n -> new int[] {n, n});
  }
}
