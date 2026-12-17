package irvine.oeis.a210;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A210902 Number of n X n 0..2 symmetric matrices with every element equal to zero, two or three horizontal and vertical neighbors, and new values 0..2 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210902 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A210902() {
    super(3, 0b01101, true);
  }
}
