package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198538 T(n,k)=Number of 2nX2k 0..4 arrays with values 0..4 introduced in row major order and each element equal to an even number of horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198538 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198538() {
    super(5, Degree.EVEN, false, 2);
  }
}
