package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203846 T(n,k)=Number of nXk 0..3 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A203846 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203846() {
    super(3, Rule.TWO_ORTHOGONAL);
  }
}
