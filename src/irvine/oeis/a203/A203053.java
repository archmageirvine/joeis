package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203053
 * @author Gregory Morse
 */
public class A203053 extends ArraySelector {

  /** Construct the sequence. */
  public A203053() {
    super(1, new OrderedNeighborArray(5, Rule.ORTHOGONAL), 1, n -> new int[] {n, 4});
  }
}
