package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A401831 Number of permutations of {1..n} such that no two primes are adjacent.
 * @author Gregory Morse
 */
public class A401831 extends LambdaSequence {

  /** Construct the sequence. */
  public A401831() {
    super(0, n ->
      new Q(Functions.FACTORIAL.z(Z.valueOf(n).subtract(Functions.PRIME_PI.z(n)))
        .multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(Functions.PRIME_PI.z(n)).add(1))),
        Functions.FACTORIAL.z(Z.valueOf(n).subtract(Functions.PRIME_PI.z(n))
        .subtract(Functions.PRIME_PI.z(n)).add(1))).floor());
  }
}
