package irvine.oeis.a160;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A160477 Row sums of the Zeta triangle A160474.
 * @author Gregory Morse
 */
public class A160477 extends RowSumSequence {

  /** Construct the sequence. */
  public A160477() {
    super(2, new A160474());
  }
}
