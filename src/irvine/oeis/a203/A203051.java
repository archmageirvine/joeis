package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203051
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203051 extends ArraySelector {

  /** Construct the sequence. */
  public A203051() {
    super(1, new OrderedNeighborArray(5, Rule.ORTHOGONAL), 1, n -> new int[] {n, 2});
  }
}
