package irvine.oeis.a104;

import irvine.oeis.a000.A000045;
import irvine.oeis.base.ConsecutiveConcatenation;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A104285 Primes which are the concatenation of four consecutive Fibonacci numbers.
 * @author Georg Fischer
 */
public class A104285 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A104285() {
    super(new ConsecutiveConcatenation(1, new A000045().skip(1), 4, false));
  }
}
