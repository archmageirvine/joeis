package irvine.oeis.a113;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A113997 Row sums of triangle A113993, where column k equals column 0 of A113983^(k+1).
 * @author Gregory Morse
 */
public class A113997 extends RowSumSequence {

  /** Construct the sequence. */
  public A113997() {
    super(new A113993());
  }
}
