package irvine.oeis.a049;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A049442 Numbers n such that sum of first n consecutive prime numbers is pandigital (includes all 10 digits exactly once).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A049442 extends FiniteSequence {

  protected enum Output {
    INDEX, PRIME, SUM
  }

  protected A049442(final Output output) {
    super(1, FINITE, new Z[0]);
    final Fast primes = new Fast();
    long sum = 0;
    long p = 1;
    for (long n = 1; ; ++n) {
      p = primes.nextPrime(p);
      sum += p;
      if (sum >= 10000000000L) {
        break;
      }
      if (Functions.SYNDROME.i(sum) == 1023) {
        add(Z.valueOf(output == Output.INDEX ? n : output == Output.PRIME ? p : sum));
      }
    }
  }

  /** Construct the sequence. */
  public A049442() {
    this(Output.INDEX);
  }
}
