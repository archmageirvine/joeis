package irvine.oeis.a230;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002113;

/**
 * A230807 The smallest of n consecutive palindromic numbers which are all primes.
 * @author Georg Fischer, Gregory Morse
 */
public class A230807 extends FiniteSequence {

  /** Construct the sequence. */
  public A230807() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final A002113 palindromes = new A002113();
    Z start = Z.ZERO;
    int best = 0;
    int run = 0;
    // No five consecutive palindromes are all prime.
    while (best < 4) {
      final Z p = palindromes.next();
      if (prime.isPrime(p)) {
        if (run == 0) {
          start = p;
        }
        if (++run > best) {
          best = run;
          add(start);
        }
      } else {
        run = 0;
      }
    }
  }
}
