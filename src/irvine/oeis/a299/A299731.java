package irvine.oeis.a299;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A299731 Number of partitions of 3*n that have exactly n prime parts.
 * @author Gregory Morse
 */
public class A299731 extends EulerTransform {
  private static final Fast PRIME = new Fast();

  /** Construct the sequence. */
  public A299731() {
    // Reserve 2 for each prime part. An upgrade from 2 to p costs p - 2.
    // At most n upgrades can be bought with the remaining n, so no length cap is needed.
    super(0, new LambdaSequence(1, n -> Z.valueOf((PRIME.isPrime(n) ? 0 : 1)
      + (PRIME.isPrime(n + 2) ? 1 : 0))), 1);
  }
}
