package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203840 Number of n X 2 0..3 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203840 extends ArraySelector {

  /** Construct the sequence. */
  public A203840() {
    super(1, new OrderedNeighborArray(3, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 2});
  }
}
