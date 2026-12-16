package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198408 T(n,k) = Number of 2n X 2k 0..4 arrays with values 0..4 introduced in row major order and each element equal to exactly one horizontal and vertical neighbor.
 * @author Gregory Morse
 */
public class A198408 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198408() {
    super(5, Degree.ONE, false, 2);
  }
}
