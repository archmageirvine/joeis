package irvine.oeis.a105;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A105618 Row sums of triangle A105615.
 * @author Gregory Morse
 */
public class A105618 extends RowSumSequence {

  /** Construct the sequence. */
  public A105618() {
    super(new A105615());
  }
}
