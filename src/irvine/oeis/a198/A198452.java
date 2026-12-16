package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198452 T(n,k)=Number of 2nX2k 0..2 arrays with values 0..2 introduced in row major order and each element unequal to exactly two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198452 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198452() {
    super(3, Degree.TWO, true, 2);
  }
}
