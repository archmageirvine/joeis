package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203389
 * @author Gregory Morse
 */
public class A203389 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203389() {
    super(6, Rule.TWO_ORTHOGONAL);
  }
}
