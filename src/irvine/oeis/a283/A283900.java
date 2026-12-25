package irvine.oeis.a283;

import irvine.oeis.recur.FiniteHofstadterSequence;

/**
 * A283900 Relative of Hofstadter Q-sequence: a(-769) = 770, a(-768) = 4, a(-767) = 770, a(-766) = 4; thereafter a(n) = a(n-a(n-1)) + a(n-a(n-2)).
 * @author Gregory Morse
 */
public class A283900 extends FiniteHofstadterSequence {

  /** Construct the sequence. */
  public A283900() {
    super(-769, 770, 4, 770, 4);
  }
}
