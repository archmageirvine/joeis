package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203094 Number of nX1 0..3 arrays with every nonzero element less than or equal to some horizontal or vertical neighbor.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203094 extends ArraySelector {

  /** Construct the sequence. */
  public A203094() {
    super(1, new OrderedNeighborArray(3, Rule.ORTHOGONAL), 1, n -> new int[] {n, 1});
  }
}
