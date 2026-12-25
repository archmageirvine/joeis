package irvine.oeis.a283;

import irvine.oeis.recur.FiniteHofstadterSequence;

/**
 * A283899 Relative of Hofstadter Q-sequence: a(-399) = 400, a(-398) = 4, a(-397) = 400, a(-396) = 4; thereafter a(n) = a(n-a(n-1)) + a(n-a(n-2)).
 * @author Gregory Morse
 */
public class A283899 extends FiniteHofstadterSequence {

  /** Construct the sequence. */
  public A283899() {
    super(-399, 400, 4, 400, 4);
  }
}
