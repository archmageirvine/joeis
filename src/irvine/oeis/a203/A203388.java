package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203388 Number of nX7 0..6 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203388 extends ArraySelector {

  /** Construct the sequence. */
  public A203388() {
    super(1, new OrderedNeighborArray(6, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 7});
  }
}
