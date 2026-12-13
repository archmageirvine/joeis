package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203272
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203272 extends ArraySelector {

  /** Construct the sequence. */
  public A203272() {
    super(1, new OrderedNeighborArray(5, Rule.NW_E_S), 1, n -> new int[] {n, 3});
  }
}
