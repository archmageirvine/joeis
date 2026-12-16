package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;

/**
 * A185409 T(n,k)=1/7 the number of nXk 0..6 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185409 extends FixedColorNeighborArray {

  /** Construct the sequence. */
  public A185409() {
    super(7);
  }
}
