package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;

/**
 * A185559 T(n,k)=1/3 the number of nXk 0..2 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185559 extends FixedColorNeighborArray {

  /** Construct the sequence. */
  public A185559() {
    super(3);
  }
}
