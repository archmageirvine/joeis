package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203442
 * @author Gregory Morse
 */
public class A203442 extends ArraySelector {

  /** Construct the sequence. */
  public A203442() {
    super(1, new OrderedNeighborArray(7, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, 7});
  }
}
