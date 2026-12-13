package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203546 Number of n X 4 0..4 arrays with every nonzero element less than or equal to some NW, E or S neighbor.
 * @author Gregory Morse
 */
public class A203546 extends ArraySelector {

  /** Construct the sequence. */
  public A203546() {
    super(1, new OrderedNeighborArray(4, Rule.NW_E_S), 1, n -> new int[] {n, 4});
  }
}
