package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199133 T(n,k)=Number of nXk 0..2 arrays with values 0..2 introduced in row major order, the number of instances of each value within one of each other, and no element equal to any horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A199133 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199133() {
    super(3, Degree.ZERO, false, 1, true);
  }
}
