package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202888
 * @author Gregory Morse
 */
public class A202888 extends ArraySelector {

  /** Construct the sequence. */
  public A202888() {
    super(1, new OrderedNeighborArray(2, Rule.ORTHOGONAL), 1, n -> new int[] {n, 7});
  }
}
