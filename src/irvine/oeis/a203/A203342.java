package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203342
 * @author Gregory Morse
 */
public class A203342 extends ArraySelector {

  /** Construct the sequence. */
  public A203342() {
    super(1, new OrderedNeighborArray(4, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 4});
  }
}
