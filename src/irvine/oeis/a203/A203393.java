package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203393
 * @author Gregory Morse
 */
public class A203393 extends ArraySelector {

  /** Construct the sequence. */
  public A203393() {
    super(1, new OrderedNeighborArray(3, Rule.NW_E_S), 1, n -> new int[] {n, 4});
  }
}
