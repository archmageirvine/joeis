package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211093 1/4 the number of n X n 0..3 symmetric matrices with every element equal to zero, two, three or four horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211093 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211093() {
    super(4, 0b11101, false);
  }
}
