package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211042 1/3 the number of n X n 0..2 symmetric matrices with every element equal to zero, two or three horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211042 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211042() {
    super(3, 0b01101, false);
  }
}
