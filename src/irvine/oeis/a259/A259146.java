package irvine.oeis.a259;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.a007.A007809;

/**
 * A259146 Smallest prime with first n digits distinct.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A259146 extends A007809 {

  /** Construct the sequence. */
  public A259146() {
    // Every ten-digit permutation is divisible by 3. Appending a digit
    // to the least permutation already gives a prime.
    long p = 10;
    for (int d = 2; d < 10; ++d) {
      p = 10 * p + d;
    }
    add(Z.valueOf(new Fast().nextPrime(10 * p)));
  }
}
