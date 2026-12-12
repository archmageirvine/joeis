package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203336
 * @author Gregory Morse
 */
public class A203336 extends ArraySelector {

  /** Construct the sequence. */
  public A203336() {
    super(1, new OrderedNeighborArray(5, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 6});
  }
}
