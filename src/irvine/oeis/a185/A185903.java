package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;

/**
 * A185903 T(n,k)=1/8 the number of nXk 0..7 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185903 extends FixedColorNeighborArray {

  /** Construct the sequence. */
  public A185903() {
    super(8);
  }
}
