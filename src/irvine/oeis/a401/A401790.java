package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A401790 Number of permutations of {1..n} such that all primes are in prime positions.
 * @author Gregory Morse
 */
public class A401790 extends LambdaSequence {

  /** Construct the sequence. */
  public A401790() {
    super(0, n ->
      Functions.FACTORIAL.z(Functions.PRIME_PI.z(n)).multiply(Functions.FACTORIAL.z(Z.valueOf(n)
        .subtract(Functions.PRIME_PI.z(n)))));
  }
}
