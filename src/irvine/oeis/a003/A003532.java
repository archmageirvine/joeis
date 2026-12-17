package irvine.oeis.a003;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FiniteSequence;

/**
 * A003532 Divisors of 2^24 - 1.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A003532 extends FiniteSequence {

  /** Construct the sequence. */
  public A003532() {
    super(1, FINITE, Jaguar.factor((1L << 24) - 1).divisorsSorted());
  }
}
