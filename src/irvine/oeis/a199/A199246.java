package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199246 T(n,k)=Number of nXk 0..2 arrays with values 0..2 introduced in row major order, the number of instances of each value within one of each other, and every element equal to zero or two horizontal or vertical neighbors.
 * @author Gregory Morse
 */
public class A199246 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199246() {
    super(3, Degree.ZERO_OR_TWO, false, 1, true);
  }
}
