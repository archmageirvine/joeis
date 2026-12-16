package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199523 T(n,k)=Number of nXk 0..3 arrays with values 0..3 introduced in row major order, the number of instances of each value within one of each other, and every element equal to two or fewer horizontal or vertical neighbors.
 * @author Gregory Morse
 */
public class A199523 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199523() {
    super(4, Degree.AT_MOST_TWO, false, 1, true);
  }
}
