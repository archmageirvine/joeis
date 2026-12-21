package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A374006 Product of the first n primes greater than or equal to n.
 * @author Gregory Morse
 */
public class A374006 extends LambdaSequence {

  /** Construct the sequence. */
  public A374006() {
    super(0, n ->
      Integers.SINGLETON.product(Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).add(1).longValueExact(),
        Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).add(n).longValueExact(),
        i -> Functions.PRIME.z(i)));
  }
}
