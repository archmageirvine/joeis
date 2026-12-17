package irvine.oeis.a210;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A210921 Number of n X n 0..3 symmetric matrices with every element equal to zero or two horizontal and vertical neighbors, and new values 0..3 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210921 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A210921() {
    super(4, 0b00101, true);
  }
}
