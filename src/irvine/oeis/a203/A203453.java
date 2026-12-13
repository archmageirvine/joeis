package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203453 Number of n X n 0..2 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203453 extends ArraySelector {

  /** Construct the sequence. */
  public A203453() {
    super(1, new OrderedNeighborArray(2, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, n});
  }
}
