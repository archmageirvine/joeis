package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203331
 * @author Gregory Morse
 */
public class A203331 extends ArraySelector {

  /** Construct the sequence. */
  public A203331() {
    super(1, new OrderedNeighborArray(5, Rule.TWO_ORTHOGONAL), 1, n -> new int[] {n, n});
  }
}
