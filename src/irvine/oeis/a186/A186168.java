package irvine.oeis.a186;

import irvine.oeis.FixedColorNeighborArray;

/**
 * A186168 T(n,k)=1/4 the number of nXk 0..3 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A186168 extends FixedColorNeighborArray {

  /** Construct the sequence. */
  public A186168() {
    super(4);
  }
}
