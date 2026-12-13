package irvine.oeis.a300;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A300820 Length of the longest sequence of consecutive primes in the prime factorization of n. a(1) = 0.
 * @author Gregory Morse
 */
public class A300820 extends LambdaSequence {

  private static final Fast PRIME = new Fast();

  private static Z run(final long n, final boolean initial) {
    Z prev = Z.ONE;
    int count = 0;
    int max = 0;
    for (final Z p : Jaguar.factor(n).toZArray()) {
      if (count != 0 && !p.equals(PRIME.nextPrime(prev))) {
        if (initial) {
          break;
        }
        count = 0;
      }
      max = Math.max(max, ++count);
      prev = p;
    }
    return Z.valueOf(max);
  }

  /** Construct the sequence. */
  public A300820() {
    this(false);
  }

  /**
   * Choose which run of consecutive primes to count.
   * @param initial whether to use the first run instead of the longest
   */
  protected A300820(final boolean initial) {
    super(1, n -> run(n, initial));
  }
}
