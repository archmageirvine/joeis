package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198532 T(n,k)=Number of 2nX2k 0..2 arrays with values 0..2 introduced in row major order and each element equal to exactly one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A198532 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198532() {
    super(3, Degree.ONE, false, 2);
  }
}
