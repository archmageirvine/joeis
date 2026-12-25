package irvine.oeis.a378;

import irvine.oeis.base.PeriodicInverseRunLength;

/**
 * A378307 a(n) is the number of terms in row n of the array A378303.
 * @author Gregory Morse
 */
public class A378307 extends PeriodicInverseRunLength {

  /** Construct the sequence. */
  public A378307() {
    super(Output.LENGTHS, 0, 1, 2, 2);
  }
}
