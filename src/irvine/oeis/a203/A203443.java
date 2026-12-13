package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203443
 * @author Gregory Morse
 */
public class A203443 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203443() {
    super(7, Rule.TWO_ORTHOGONAL);
  }
}
