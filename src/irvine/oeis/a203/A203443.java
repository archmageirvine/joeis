package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203443 T(n,k)=Number of nXk 0..7 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203443 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203443() {
    super(7, Rule.TWO_ORTHOGONAL);
  }
}
