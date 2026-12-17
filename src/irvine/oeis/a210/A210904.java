package irvine.oeis.a210;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A210904 Number of n X n 0..2 symmetric matrices with every element equal to zero, one, two or three horizontal and vertical neighbors, and new values 0..2 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210904 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A210904() {
    super(3, 0b01111, true);
  }
}
