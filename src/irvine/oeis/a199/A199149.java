package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199149 T(n,k)=Number of nXk 0..3 arrays with values 0..3 introduced in row major order and each element equal to one or two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A199149 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199149() {
    super(4, Degree.ONE_OR_TWO, false, 1);
  }
}
