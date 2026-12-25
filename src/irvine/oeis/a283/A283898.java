package irvine.oeis.a283;

import irvine.oeis.recur.FiniteHofstadterSequence;

/**
 * A283898 Relative of Hofstadter Q-sequence: a(-311) = 312, a(-310) = 4, a(-309) = 312, a(-308) = 4; thereafter a(n) = a(n-a(n-1)) + a(n-a(n-2)).
 * @author Gregory Morse
 */
public class A283898 extends FiniteHofstadterSequence {

  /** Construct the sequence. */
  public A283898() {
    super(-311, 312, 4, 312, 4);
  }
}
