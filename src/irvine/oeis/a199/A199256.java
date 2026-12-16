package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199256 T(n,k)=Number of nXk 0..3 arrays with values 0..3 introduced in row major order, the number of instances of each value within one of each other, and no element equal to any horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A199256 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199256() {
    super(4, Degree.ZERO, false, 1, true);
  }
}
