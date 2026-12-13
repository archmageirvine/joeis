package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203501 Number of nX3 0..6 arrays with every nonzero element less than or equal to some NW, E or S neighbor.
 * @author Gregory Morse
 */
public class A203501 extends ArraySelector {

  /** Construct the sequence. */
  public A203501() {
    super(1, new OrderedNeighborArray(6, Rule.NW_E_S), 1, n -> new int[] {n, 3});
  }
}
