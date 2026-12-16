package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198209 T(n,k)=Number of 2nX2k 0..3 arrays with values 0..3 introduced in row major order and each element unequal to exactly two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198209 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198209() {
    super(4, Degree.TWO, true, 2);
  }
}
