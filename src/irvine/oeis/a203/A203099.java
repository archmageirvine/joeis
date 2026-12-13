package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203099 Number of nX6 0..3 arrays with every nonzero element less than or equal to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A203099 extends ArraySelector {

  /** Construct the sequence. */
  public A203099() {
    super(1, new OrderedNeighborArray(3, Rule.ORTHOGONAL), 1, n -> new int[] {n, 6});
  }
}
