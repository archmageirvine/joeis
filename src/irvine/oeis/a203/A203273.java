package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203273
 * @author Gregory Morse
 */
public class A203273 extends ArraySelector {

  /** Construct the sequence. */
  public A203273() {
    super(1, new OrderedNeighborArray(5, Rule.NW_E_S), 1, n -> new int[] {n, 4});
  }
}
