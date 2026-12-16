package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199655 T(n,k) = Number of n X k 0..2 arrays with values 0..2 introduced in row major order and each element equal to no more than two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A199655 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199655() {
    super(3, Degree.AT_MOST_TWO, false, 1);
  }
}
