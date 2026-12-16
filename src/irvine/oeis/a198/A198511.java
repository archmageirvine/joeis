package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198511 T(n,k)=Number of 2nX2k 0..4 arrays with values 0..4 introduced in row major order and each element unequal to exactly two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198511 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198511() {
    super(5, Degree.TWO, true, 2);
  }
}
