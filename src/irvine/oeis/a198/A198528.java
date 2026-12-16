package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198528 T(n,k) is the number of n X k 0..4 arrays with values 0..4 introduced in row major order and each element equal to no more than two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A198528 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198528() {
    super(5, Degree.AT_MOST_TWO, false, 1);
  }
}
