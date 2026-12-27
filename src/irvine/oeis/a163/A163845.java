package irvine.oeis.a163;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A163845 Row sums of triangle A163842.
 * @author Gregory Morse
 */
public class A163845 extends RowSumSequence {

  /** Construct the sequence. */
  public A163845() {
    super(0, new A163842());
  }
}
