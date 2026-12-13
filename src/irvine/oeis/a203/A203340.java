package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203340
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203340 extends ArraySelector {

  /** Construct the sequence. */
  public A203340() {
    super(1, new OrderedNeighborArray(4, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 2});
  }
}
