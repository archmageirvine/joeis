package irvine.oeis.a173;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A173215 Row sums of triangle A173210.
 * @author Gregory Morse
 */
public class A173215 extends RowSumSequence {

  /** Construct the sequence. */
  public A173215() {
    super(new A173210());
  }
}
