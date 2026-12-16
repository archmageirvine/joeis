package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198642 T(n,k)=Number of 2nX2k 0..2 arrays with values 0..2 introduced in row major order and each element equal to an even number of horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198642 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198642() {
    super(3, Degree.EVEN, false, 2);
  }
}
