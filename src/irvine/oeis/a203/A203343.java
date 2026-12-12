package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203343
 * @author Gregory Morse
 */
public class A203343 extends ArraySelector {

  /** Construct the sequence. */
  public A203343() {
    super(1, new OrderedNeighborArray(4, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 5});
  }
}
