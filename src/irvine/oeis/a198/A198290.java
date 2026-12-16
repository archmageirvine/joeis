package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198290 T(n,k)=Number of 2nX2k 0..3 arrays with values 0..3 introduced in row major order and each element equal to exactly one horizontal and vertical neighbor.
 * @author Gregory Morse
 */
public class A198290 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198290() {
    super(4, Degree.ONE, false, 2);
  }
}
