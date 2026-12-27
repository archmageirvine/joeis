package irvine.oeis.a217;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A217396 Prime indices of Euler's lucky numbers.
 * @author Georg Fischer, Gregory Morse
 */
public class A217396 extends FiniteSequence {

  /** Construct the sequence. */
  public A217396() {
    super(1, FINITE, new Z[0]);
    // The class number one theorem bounds Euler's lucky numbers by 41.
    final Fast prime = new Fast();
    int index = 0;
    for (long p = 2; p <= 41; p = prime.nextPrime(p)) {
      ++index;
      int m = 2;
      while (m < p && prime.isPrime(m * (m - 1) + p)) {
        ++m;
      }
      if (m == p) {
        add(Z.valueOf(index));
      }
    }
  }
}
