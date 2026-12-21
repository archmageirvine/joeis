package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336814 Denominator of the average distance among first n primes.
 * @author Gregory Morse
 */
public class A336814 extends LambdaSequence {

  /** Construct the sequence. */
  public A336814() {
    super(2, n ->
      new Q(2, Z.valueOf(n).subtract(1).multiply(n)).multiply(Integers.SINGLETON.sum(2, n,
        j -> Integers.SINGLETON.sum(1, Z.valueOf(j).subtract(1).longValueExact(),
        i -> Functions.PRIME.z(j).subtract(Functions.PRIME.z(i))))).den());
  }
}
