package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203546
 * @author Gregory Morse
 */
public class A203546 extends ArraySelector {

  /** Construct the sequence. */
  public A203546() {
    super(1, new OrderedNeighborArray(4, Rule.NW_E_S), 1, n -> new int[] {n, 4});
  }
}
