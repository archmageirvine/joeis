package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203258 Number of nX4 0..7 arrays with every nonzero element less than or equal to some NW, E or S neighbor.
 * @author Gregory Morse
 */
public class A203258 extends ArraySelector {

  /** Construct the sequence. */
  public A203258() {
    super(1, new OrderedNeighborArray(7, Rule.NW_E_S), 1, n -> new int[] {n, 4});
  }
}
