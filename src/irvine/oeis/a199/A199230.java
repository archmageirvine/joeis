package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199230 T(n,k) = Number of n X k 0..2 arrays with values 0..2 introduced in row major order, the number of instances of each value within one of each other, and every element equal to zero or one horizontal or vertical neighbors.
 * @author Gregory Morse
 */
public class A199230 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199230() {
    super(3, Degree.AT_MOST_ONE, false, 1, true);
  }
}
