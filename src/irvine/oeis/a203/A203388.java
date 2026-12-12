package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203388
 * @author Gregory Morse
 */
public class A203388 extends ArraySelector {

  /** Construct the sequence. */
  public A203388() {
    super(1, new OrderedNeighborArray(6, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 7});
  }
}
