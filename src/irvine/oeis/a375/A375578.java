package irvine.oeis.a375;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A375578 Antidiagonal sums of A375577.
 * @author Gregory Morse
 */
public class A375578 extends RowSumSequence {

  /** Construct the sequence. */
  public A375578() {
    super(0, new A375577());
  }
}
