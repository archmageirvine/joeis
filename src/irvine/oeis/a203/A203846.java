package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203846
 * @author Gregory Morse
 */
public class A203846 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203846() {
    super(3, Rule.TWO_ORTHOGONAL);
  }
}
