package irvine.oeis.a185;

import irvine.oeis.FixedColorNeighborArray;

/**
 * A185835 T(n,k)=Half the number of nXk binary arrays with every element equal to exactly one or two of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A185835 extends FixedColorNeighborArray {

  /** Construct the sequence. */
  public A185835() {
    super(2);
  }
}
