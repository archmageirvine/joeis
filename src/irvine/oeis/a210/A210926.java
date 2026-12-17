package irvine.oeis.a210;

import irvine.oeis.array.SymmetricNeighborCounts;

/**
 * A210926 Number of n X n 0..3 symmetric matrices with every element equal to one, two or three horizontal and vertical neighbors, and new values 0..3 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210926 extends SymmetricNeighborCounts {

  /** Construct the sequence. */
  public A210926() {
    super(4, 0b01110, true);
  }
}
