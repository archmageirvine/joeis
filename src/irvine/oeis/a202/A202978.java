package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202978
 * @author Gregory Morse
 */
public class A202978 extends ArraySelector {

  /** Construct the sequence. */
  public A202978() {
    super(1, new OrderedNeighborArray(1, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 7});
  }
}
