package irvine.oeis.a197;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FiniteSequence;

/**
 * A197318 Divisors of the repunit 111111111111 = A002275(12).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A197318 extends FiniteSequence {

  /** Construct the sequence. */
  public A197318() {
    super(1, FINITE, Jaguar.factor(111111111111L).divisorsSorted());
  }
}
