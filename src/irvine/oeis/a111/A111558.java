package irvine.oeis.a111;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A111558 Row sums of triangle A111553.
 * @author Gregory Morse
 */
public class A111558 extends RowSumSequence {

  /** Construct the sequence. */
  public A111558() {
    super(0, new A111553());
  }
}
