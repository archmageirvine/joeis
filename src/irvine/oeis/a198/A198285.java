package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198285 T(n,k)=Number of 2nX2k 0..2 arrays with values 0..2 introduced in row major order and each element equal to exactly two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198285 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198285() {
    super(3, Degree.TWO, false, 2);
  }
}
