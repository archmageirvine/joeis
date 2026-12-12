package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202910
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A202910 extends ArraySelector {

  /** Construct the sequence. */
  public A202910() {
    super(1, new OrderedNeighborArray(7, Rule.ORTHOGONAL), 1, n -> new int[] {n, 2});
  }
}
