package irvine.oeis.a197;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FiniteSequence;

/**
 * A197309 Divisors of the 9th repunit 111111111.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A197309 extends FiniteSequence {

  /** Construct the sequence. */
  public A197309() {
    super(1, FINITE, Jaguar.factor(111111111).divisorsSorted());
  }
}
