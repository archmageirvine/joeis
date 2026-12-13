package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203384 Number of nX3 0..6 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203384 extends ArraySelector {

  /** Construct the sequence. */
  public A203384() {
    super(1, new OrderedNeighborArray(6, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 3});
  }
}
