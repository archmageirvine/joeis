package irvine.oeis.a283;

import irvine.oeis.recur.FiniteHofstadterSequence;

/**
 * A283897 Relative of Hofstadter Q-sequence: a(-90) = 91, a(-89) = 2; thereafter a(n) = a(n-a(n-1)) + a(n-a(n-2)).
 * @author Gregory Morse
 */
public class A283897 extends FiniteHofstadterSequence {

  /** Construct the sequence. */
  public A283897() {
    super(-90, 91, 2);
  }
}
