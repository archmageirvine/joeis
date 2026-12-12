package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203065
 * @author Gregory Morse
 */
public class A203065 extends ArraySelector {

  /** Construct the sequence. */
  public A203065() {
    super(1, new OrderedNeighborArray(6, Rule.ORTHOGONAL), 1, n -> new int[] {n, 7});
  }
}
