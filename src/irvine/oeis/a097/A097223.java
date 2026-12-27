package irvine.oeis.a097;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A097223 Prime numbers p such that p = prime(n) and n = product of the digits of p.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A097223 extends FiniteSequence {

  /** Construct the sequence. */
  public A097223() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    long n = 0;
    for (long p = 2; size() < 3; p = prime.nextPrime(p)) {
      if (Functions.DIGIT_PRODUCT.l(p) == ++n) {
        add(Z.valueOf(p));
      }
    }
  }
}
