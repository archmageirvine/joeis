package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199101 T(n,k)=Number of nXk 0..2 arrays with values 0..2 introduced in row major order, the number of instances of each value within one of each other, and every element equal to two or fewer horizontal or vertical neighbors.
 * @author Gregory Morse
 */
public class A199101 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199101() {
    super(3, Degree.AT_MOST_TWO, false, 1, true);
  }
}
