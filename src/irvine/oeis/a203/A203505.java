package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203505 Number of nX7 0..6 arrays with every nonzero element less than or equal to some NW, E or S neighbor.
 * @author Gregory Morse
 */
public class A203505 extends ArraySelector {

  /** Construct the sequence. */
  public A203505() {
    super(1, new OrderedNeighborArray(6, Rule.NW_E_S), 1, n -> new int[] {n, 7});
  }
}
