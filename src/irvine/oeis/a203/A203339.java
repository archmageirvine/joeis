package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203339 Number of n X n 0..4 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203339 extends ArraySelector {

  /** Construct the sequence. */
  public A203339() {
    super(1, new OrderedNeighborArray(4, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, n});
  }
}
