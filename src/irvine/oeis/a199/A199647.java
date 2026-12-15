package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199647
 * @author Gregory Morse
 */
public class A199647 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199647() {
    super(3, Degree.ONE_OR_TWO, false, 1);
  }
}
