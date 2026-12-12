package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203095
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203095 extends ArraySelector {

  /** Construct the sequence. */
  public A203095() {
    super(1, new OrderedNeighborArray(3, Rule.ORTHOGONAL), 1, n -> new int[] {n, 2});
  }
}
