package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203346 T(n,k)=Number of nXk 0..4 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203346 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203346() {
    super(4, Rule.TWO_ORTHOGONAL);
  }
}
