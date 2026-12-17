package irvine.oeis.a210;

import irvine.oeis.array.SymmetricDegreeTwo;

/**
 * A210920 Number of (2n)X(2n) 0..3 symmetric matrices with every element equal to two horizontal and vertical neighbors, and new values 0..3 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210920 extends SymmetricDegreeTwo {

  /** Construct the sequence. */
  public A210920() {
    super(4, true);
  }
}
