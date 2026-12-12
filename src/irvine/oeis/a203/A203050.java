package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203050
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203050 extends ArraySelector {

  /** Construct the sequence. */
  public A203050() {
    super(1, new OrderedNeighborArray(5, Rule.ORTHOGONAL), 1, n -> new int[] {n, 1});
  }
}
