package irvine.oeis.a283;

import irvine.oeis.recur.FiniteHofstadterSequence;

/**
 * A283901 Relative of Hofstadter Q-sequence: a(-310) = 4, a(-309) = 311, a(-308) = 4, a(-307) = 311; thereafter a(n) = a(n-a(n-1)) + a(n-a(n-2)).
 * @author Gregory Morse
 */
public class A283901 extends FiniteHofstadterSequence {

  /** Construct the sequence. */
  public A283901() {
    super(-310, 4, 311, 4, 311);
  }
}
