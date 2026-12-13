package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203460
 * @author Gregory Morse
 */
public class A203460 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203460() {
    super(2, Rule.TWO_ORTHOGONAL);
  }
}
