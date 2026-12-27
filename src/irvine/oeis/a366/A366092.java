package irvine.oeis.a366;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.a007.A007504;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366092 Distance from the sum of the first n primes to the nearest prime.
 * @author Gregory Morse
 */
public class A366092 extends SimpleTransformSequence {

  private static final Fast PRIME = new Fast();

  /** Construct the sequence. */
  public A366092() {
    super(0, new A007504(), n -> {
      if (n.compareTo(Z.TWO) < 0) {
        return Z.TWO.subtract(n);
      }
      if (PRIME.isPrime(n)) {
        return Z.ZERO;
      }
      return n.subtract(PRIME.prevPrime(n)).min(PRIME.nextPrime(n).subtract(n));
    });
  }
}
