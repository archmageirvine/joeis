package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203338 T(n,k)=Number of nXk 0..5 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203338 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203338() {
    super(5, Rule.TWO_ORTHOGONAL);
  }
}
