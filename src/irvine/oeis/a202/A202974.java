package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202974 Number of n X 3 0..1 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A202974 extends ArraySelector {

  /** Construct the sequence. */
  public A202974() {
    super(1, new OrderedNeighborArray(1, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 3});
  }
}
