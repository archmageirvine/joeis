package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203457
 * @author Gregory Morse
 */
public class A203457 extends ArraySelector {

  /** Construct the sequence. */
  public A203457() {
    super(1, new OrderedNeighborArray(2, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 5});
  }
}
