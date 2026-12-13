package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203331 Number of n X n 0..5 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203331 extends ArraySelector {

  /** Construct the sequence. */
  public A203331() {
    super(1, new OrderedNeighborArray(5, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, n});
  }
}
