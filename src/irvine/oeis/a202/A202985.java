package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202985 Number of nX5 0..2 arrays with every nonzero element less than or equal to some NW, E or S neighbor.
 * @author Gregory Morse
 */
public class A202985 extends ArraySelector {

  /** Construct the sequence. */
  public A202985() {
    super(1, new OrderedNeighborArray(2, Rule.NW_E_S), 1, n -> new int[] {n, 5});
  }
}
