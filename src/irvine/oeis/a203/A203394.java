package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203394
 * @author Gregory Morse
 */
public class A203394 extends ArraySelector {

  /** Construct the sequence. */
  public A203394() {
    super(1, new OrderedNeighborArray(3, Rule.NW_E_S), 1, n -> new int[] {n, 5});
  }
}
