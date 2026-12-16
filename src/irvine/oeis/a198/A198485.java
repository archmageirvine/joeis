package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198485 T(n,k)=Number of 2nX2k 0..3 arrays with values 0..3 introduced in row major order and each element equal to an even number of horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198485 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198485() {
    super(4, Degree.EVEN, false, 2);
  }
}
