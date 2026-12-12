package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203338
 * @author Gregory Morse
 */
public class A203338 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203338() {
    super(5, Rule.TWO_ORTHOGONAL);
  }
}
