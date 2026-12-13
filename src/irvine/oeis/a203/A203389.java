package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203389 T(n,k)=Number of nXk 0..6 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203389 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203389() {
    super(6, Rule.TWO_ORTHOGONAL);
  }
}
