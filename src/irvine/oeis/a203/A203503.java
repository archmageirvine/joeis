package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203503
 * @author Gregory Morse
 */
public class A203503 extends ArraySelector {

  /** Construct the sequence. */
  public A203503() {
    super(1, new OrderedNeighborArray(6, Rule.NW_E_S), 1, n -> new int[] {n, 5});
  }
}
