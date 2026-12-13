package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203439 Number of n X 4 0..7 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203439 extends ArraySelector {

  /** Construct the sequence. */
  public A203439() {
    super(1, new OrderedNeighborArray(7, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 4});
  }
}
