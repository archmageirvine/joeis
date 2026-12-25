package irvine.oeis.a283;

import irvine.oeis.recur.FiniteHofstadterSequence;

/**
 * A283896 Relative of Hofstadter Q-sequence: a(-88) = 89, a(-87) = 2; thereafter a(n) = a(n-a(n-1)) + a(n-a(n-2)).
 * @author Gregory Morse
 */
public class A283896 extends FiniteHofstadterSequence {

  /** Construct the sequence. */
  public A283896() {
    super(-88, 89, 2);
  }
}
