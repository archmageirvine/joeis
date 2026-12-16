package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;

/**
 * A185540 T(n,k)=1/6 the number of nXk 0..5 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185540 extends FixedColorNeighborArray {

  /** Construct the sequence. */
  public A185540() {
    super(6);
  }
}
