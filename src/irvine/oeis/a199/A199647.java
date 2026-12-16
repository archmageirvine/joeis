package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199647 T(n,k)=Number of nXk 0..2 arrays with values 0..2 introduced in row major order and each element equal to one or two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A199647 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199647() {
    super(3, Degree.ONE_OR_TWO, false, 1);
  }
}
