package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;

/**
 * A185825 T(n,k)=1/5 the number of nXk 0..4 arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185825 extends FixedColorNeighborArray {

  /** Construct the sequence. */
  public A185825() {
    super(5);
  }
}
