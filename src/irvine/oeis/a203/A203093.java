package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203093
 * @author Gregory Morse
 */
public class A203093 extends ArraySelector {

  /** Construct the sequence. */
  public A203093() {
    super(1, new OrderedNeighborArray(3, Rule.ORTHOGONAL), 1, n -> new int[] {n, n});
  }
}
