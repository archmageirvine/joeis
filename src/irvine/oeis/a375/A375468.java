package irvine.oeis.a375;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A375468 Row sums of A375467.
 * @author Gregory Morse
 */
public class A375468 extends RowSumSequence {
  /** Construct the sequence. */
  public A375468() {
    super(0, new A375467());
  }
}
