package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203458 Number of nX6 0..2 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203458 extends ArraySelector {

  /** Construct the sequence. */
  public A203458() {
    super(1, new OrderedNeighborArray(2, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 6});
  }
}
