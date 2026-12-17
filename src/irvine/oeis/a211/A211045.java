package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211045 1/3 the number of n X n 0..2 symmetric matrices with every element equal to zero, one or four horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211045 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211045() {
    super(3, 0b10011, false);
  }
}
