package irvine.oeis.a173;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A173224 Row sums of triangle A173220.
 * @author Gregory Morse
 */
public class A173224 extends RowSumSequence {

  /** Construct the sequence. */
  public A173224() {
    super(new A173220());
  }
}
