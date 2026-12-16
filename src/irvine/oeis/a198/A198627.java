package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198627 T(n,k)=Number of nXk 0..5 arrays with values 0..5 introduced in row major order and each element equal to at least one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A198627 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198627() {
    super(6, Degree.POSITIVE, false, 1);
  }
}
