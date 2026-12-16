package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198669 T(n,k) is the number of n X k 0..4 arrays with values 0..4 introduced in row major order and each element equal to one or two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198669 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198669() {
    super(5, Degree.ONE_OR_TWO, false, 1);
  }
}
