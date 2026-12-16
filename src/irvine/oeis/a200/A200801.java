package irvine.oeis.a200;

import irvine.oeis.NeighborDegreeArray;

/**
 * A200801 T(n,k) is the number of n X k 0..3 arrays with values 0..3 introduced in row major order and each element equal to no more than two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A200801 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A200801() {
    super(4, Degree.AT_MOST_TWO, false, 1);
  }
}
