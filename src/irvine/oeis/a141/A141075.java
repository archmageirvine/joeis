package irvine.oeis.a141;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A141075 Nonprimes of form (2*3*5*7*11-p), where p is prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A141075 extends FiniteSequence {

  /** Construct the sequence. */
  public A141075() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final long product = 2 * 3 * 5 * 7 * 11;
    for (long p = product - 1; p >= 2; --p) {
      if (prime.isPrime(p) && !prime.isPrime(product - p)) {
        add(Z.valueOf(product - p));
      }
    }
  }
}
