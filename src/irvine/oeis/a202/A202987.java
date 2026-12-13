package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202987
 * @author Gregory Morse
 */
public class A202987 extends ArraySelector {

  /** Construct the sequence. */
  public A202987() {
    super(1, new OrderedNeighborArray(2, Rule.NW_E_S), 1, n -> new int[] {n, 7});
  }
}
