package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198596 T(n,k) = Number of 2n X 2k 0..3 arrays with values 0..3 introduced in row major order and each element equal to an odd number of horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198596 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198596() {
    super(4, Degree.ODD, false, 2);
  }
}
