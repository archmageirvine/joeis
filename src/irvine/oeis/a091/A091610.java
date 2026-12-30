package irvine.oeis.a091;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A091610 Row sums of triangle A091604.
 * @author Gregory Morse
 */
public class A091610 extends RowSumSequence {

  /** Construct the sequence. */
  public A091610() {
    super(1, new A091604());
  }
}
