package irvine.oeis.a211;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A211039 1/3 the number of n X n 0..2 symmetric matrices with every element equal to zero, one or two horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A211039 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A211039() {
    super(3, 0b00111, false);
  }
}
