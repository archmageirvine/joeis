package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202882
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A202882 extends ArraySelector {

  /** Construct the sequence. */
  public A202882() {
    super(1, new OrderedNeighborArray(2, Rule.ORTHOGONAL), 1, n -> new int[] {n, 1});
  }
}
