package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203256 Number of nX2 0..7 arrays with every nonzero element less than or equal to some NW, E or S neighbor.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203256 extends ArraySelector {

  /** Construct the sequence. */
  public A203256() {
    super(1, new OrderedNeighborArray(7, Rule.NW_E_S), 1, n -> new int[] {n, 2});
  }
}
