package irvine.oeis.a274;

import irvine.oeis.recur.FiniteHofstadterSequence;

/**
 * A274058 Relative of Hofstadter Q-sequence: a(n) = max(0, n+32478) for n &lt;= 0; a(n) = a(n-a(n-1)) + a(n-a(n-2)) + a(n-a(n-3)) for n &gt; 0.
 * @author Gregory Morse
 */
public class A274058 extends FiniteHofstadterSequence {

  /** Construct the sequence. */
  public A274058() {
    super(32478);
  }
}
