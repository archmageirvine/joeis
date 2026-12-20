package irvine.oeis.a271;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a002.A002385;
import irvine.oeis.a118.A118385;
import irvine.oeis.prime.LargePrimePredicate;

/**
 * A271438 Numbers k such that the number formed by concatenating in ascending order the first k multidigit palindromic primes is prime.
 * @author Georg Fischer
 */
public class A271438 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A271438() {
    super(1, 1, new A118385(1, new A002385().skip(4), 10), new LargePrimePredicate());
  }
}
