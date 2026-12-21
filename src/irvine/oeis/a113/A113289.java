package irvine.oeis.a113;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A113289 Row sums of triangle A113288.
 * @author Gregory Morse
 */
public class A113289 extends RowSumSequence {

  /** Construct the sequence. */
  public A113289() {
    super(0, new A113288());
  }
}
