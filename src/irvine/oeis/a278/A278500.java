package irvine.oeis.a278;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A278500 a(n) = largest k such that n+1 = a prime, n+2 = 2 * a prime, ..., n+k is k times a prime, a(n) = 0 if n+1 is not a prime.
 * @author Gregory Morse
 */
public class A278500 extends LambdaSequence {

  /** Construct the sequence. */
  public A278500() {
    super(1, n -> {
      long k = 1;
      while (n % k == 0 && Predicates.PRIME.is(n / k + 1)) {
        ++k;
      }
      return Z.valueOf(k - 1);
    });
  }
}
