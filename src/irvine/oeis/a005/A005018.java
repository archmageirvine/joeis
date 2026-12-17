package irvine.oeis.a005;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FiniteSequence;

/**
 * A005018 Divisors of 20: a finite sequence associated with the Lie algebra A_4.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A005018 extends FiniteSequence {

  /** Construct the sequence. */
  public A005018() {
    super(1, FINITE, Jaguar.factor(20).divisorsSorted());
  }
}
