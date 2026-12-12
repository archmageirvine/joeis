package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203057
 * @author Gregory Morse
 */
public class A203057 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203057() {
    super(5, Rule.ORTHOGONAL);
  }
}
