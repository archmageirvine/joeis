package irvine.oeis.a160;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A160489 Row sums of the Lambda triangle A160487.
 * @author Gregory Morse
 */
public class A160489 extends RowSumSequence {

  /** Construct the sequence. */
  public A160489() {
    super(2, new A160487());
  }
}
