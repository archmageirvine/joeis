package irvine.oeis.a199;

import irvine.oeis.NeighborDegreeArray;

/**
 * A199655
 * @author Gregory Morse
 */
public class A199655 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A199655() {
    super(3, Degree.AT_MOST_TWO, false, 1);
  }
}
