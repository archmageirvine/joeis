package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203096
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A203096 extends ArraySelector {

  /** Construct the sequence. */
  public A203096() {
    super(1, new OrderedNeighborArray(3, Rule.ORTHOGONAL), 1, n -> new int[] {n, 3});
  }
}
