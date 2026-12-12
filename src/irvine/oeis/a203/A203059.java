package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203059
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203059 extends ArraySelector {

  /** Construct the sequence. */
  public A203059() {
    super(1, new OrderedNeighborArray(6, Rule.ORTHOGONAL), 1, n -> new int[] {n, 1});
  }
}
