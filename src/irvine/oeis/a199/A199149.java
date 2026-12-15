package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199149
 * @author Gregory Morse
 */
public class A199149 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199149() {
    super(4, Degree.ONE_OR_TWO, false, 1);
  }
}
