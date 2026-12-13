package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203460 T(n,k) = Number of n X k 0..2 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203460 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203460() {
    super(2, Rule.TWO_ORTHOGONAL);
  }
}
