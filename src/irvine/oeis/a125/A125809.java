package irvine.oeis.a125;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A125809 Row sums of triangle A125806.
 * @author Gregory Morse
 */
public class A125809 extends RowSumSequence {

  /** Construct the sequence. */
  public A125809() {
    super(0, new A125806());
  }
}
