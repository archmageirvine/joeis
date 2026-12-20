package irvine.oeis.a104;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.base.ConsecutiveConcatenation;
import irvine.oeis.prime.LargePrimePredicate;

/**
 * A104299 Primes which are the reverse concatenation of three consecutive Fibonacci numbers.
 * @author Georg Fischer
 */
public class A104299 extends FilterSequence {

  /** Construct the sequence. */
  public A104299() {
    super(1, new ConsecutiveConcatenation(1, new A000045().skip(1), 3, true), new LargePrimePredicate());
  }
}
