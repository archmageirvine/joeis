package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A127200 Numerator of n-th partial sum of the Van der Waerden-Ulam binary measure of the primes.
 * @author Gregory Morse
 */
public class A127200 extends LambdaSequence {

  /** Construct the sequence. */
  public A127200() {
    super(2, n ->
      Rationals.SINGLETON.sum(2, n, k -> new Q(Functions.PRIME_PI.z(k), Z.ONE.shiftLeft(k))).num());
  }
}
