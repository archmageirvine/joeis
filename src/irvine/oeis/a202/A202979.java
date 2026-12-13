package irvine.oeis.a202;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A202979 T(n,k)=Number of nXk 0..1 arrays with every nonzero element less than or equal to at least two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A202979 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A202979() {
    super(1, Rule.TWO_ORTHOGONAL);
  }
}
