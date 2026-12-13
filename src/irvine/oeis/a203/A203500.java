package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203500 Number of nX2 0..6 arrays with every nonzero element less than or equal to some NW, E or S neighbor.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203500 extends ArraySelector {

  /** Construct the sequence. */
  public A203500() {
    super(1, new OrderedNeighborArray(6, Rule.NW_E_S), 1, n -> new int[] {n, 2});
  }
}
