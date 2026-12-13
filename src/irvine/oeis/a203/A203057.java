package irvine.oeis.a203;

import irvine.oeis.OrderedNeighborArray;
import irvine.oeis.OrderedNeighborArray.Rule;

/**
 * A203057 T(n,k)=Number of nXk 0..5 arrays with every nonzero element less than or equal to some horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A203057 extends OrderedNeighborArray {

  /** Construct the sequence. */
  public A203057() {
    super(5, Rule.ORTHOGONAL);
  }
}
