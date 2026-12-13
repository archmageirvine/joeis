package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202987 Number of nX7 0..2 arrays with every nonzero element less than or equal to some NW, E or S neighbor.
 * @author Gregory Morse
 */
public class A202987 extends ArraySelector {

  /** Construct the sequence. */
  public A202987() {
    super(1, new OrderedNeighborArray(2, Rule.NW_E_S), 1, n -> new int[] {n, 7});
  }
}
