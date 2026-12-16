package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198477 T(n,k)=Number of 2nX2k 0..2 arrays with values 0..2 introduced in row major order and each element equal to an odd number of horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198477 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198477() {
    super(3, Degree.ODD, false, 2);
  }
}
