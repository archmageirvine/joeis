package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199237 T(n,k)=Number of nXk 0..2 arrays with values 0..2 introduced in row major order, the number of instances of each value within one of each other, and every element equal to at least one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A199237 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199237() {
    super(3, Degree.POSITIVE, false, 1, true);
  }
}
