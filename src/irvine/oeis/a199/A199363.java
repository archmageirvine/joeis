package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199363 T(n,k)=Number of nXk 0..3 arrays with values 0..3 introduced in row major order, the number of instances of each value within one of each other, and every element equal to one or two horizontal or vertical neighbors.
 * @author Gregory Morse
 */
public class A199363 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199363() {
    super(4, Degree.ONE_OR_TWO, false, 1, true);
  }
}
