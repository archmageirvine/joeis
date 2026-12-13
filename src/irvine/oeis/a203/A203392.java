package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203392
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203392 extends ArraySelector {

  /** Construct the sequence. */
  public A203392() {
    super(1, new OrderedNeighborArray(3, Rule.NW_E_S), 1, n -> new int[] {n, 3});
  }
}
