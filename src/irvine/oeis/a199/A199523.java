package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199523
 * @author Gregory Morse
 */
public class A199523 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199523() {
    super(4, Degree.AT_MOST_TWO, false, 1, true);
  }
}
