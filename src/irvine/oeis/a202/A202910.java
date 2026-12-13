package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202910 Number of nX2 0..7 arrays with every nonzero element less than or equal to some horizontal or vertical neighbor.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A202910 extends ArraySelector {

  /** Construct the sequence. */
  public A202910() {
    super(1, new OrderedNeighborArray(7, Rule.ORTHOGONAL), 1, n -> new int[] {n, 2});
  }
}
