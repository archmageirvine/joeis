package irvine.oeis.a208;

import irvine.oeis.a132.A132623;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A208678 Row sums of triangle A132623.
 * @author Gregory Morse
 */
public class A208678 extends RowSumSequence {

  /** Construct the sequence. */
  public A208678() {
    super(1, new A132623());
    super.next(); // Omit the zero row.
  }
}
