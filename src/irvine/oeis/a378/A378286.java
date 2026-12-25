package irvine.oeis.a378;

import irvine.oeis.base.PeriodicInverseRunLength;

/**
 * A378286 a(n) = number of terms in row n of the array A378282.
 * @author Gregory Morse
 */
public class A378286 extends PeriodicInverseRunLength {

  /** Construct the sequence. */
  public A378286() {
    super(Output.LENGTHS, 0, 1, 1, 2);
  }
}
