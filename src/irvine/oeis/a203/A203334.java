package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203334
 * @author Gregory Morse
 */
public class A203334 extends ArraySelector {

  /** Construct the sequence. */
  public A203334() {
    super(1, new OrderedNeighborArray(5, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 4});
  }
}
