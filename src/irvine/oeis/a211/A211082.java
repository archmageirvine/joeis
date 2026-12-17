package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211082 1/4 the number of n X n 0..3 symmetric matrices with every element equal to zero, one or three horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211082 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211082() {
    super(4, 0b01011, false);
  }
}
