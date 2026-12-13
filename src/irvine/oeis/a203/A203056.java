package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203056 Number of nX7 0..5 arrays with every nonzero element less than or equal to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A203056 extends ArraySelector {

  /** Construct the sequence. */
  public A203056() {
    super(1, new OrderedNeighborArray(5, Rule.ORTHOGONAL), 1, n -> new int[] {n, 7});
  }
}
