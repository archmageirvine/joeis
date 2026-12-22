package irvine.oeis.a397;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A397188 Antidiagonal sums of the array A397186.
 * @author Gregory Morse
 */
public class A397188 extends RowSumSequence {

  /** Construct the sequence. */
  public A397188() {
    super(1, new A397186());
  }
}
