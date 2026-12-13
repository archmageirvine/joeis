package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202982 Number of n X 2 0..2 arrays with every nonzero element less than or equal to some NW, E or S neighbor.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A202982 extends ArraySelector {

  /** Construct the sequence. */
  public A202982() {
    super(1, new OrderedNeighborArray(2, Rule.NW_E_S), 1, n -> new int[] {n, 2});
  }
}
