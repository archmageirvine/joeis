package irvine.oeis.a232;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A232463 Number of ways to write n = p + q - pi(q), where p and q are odd primes not exceeding n, and pi(q) is the number of primes not exceeding q.
 * @author Gregory Morse
 */
public class A232463 extends LambdaSequence {

  /** Construct the sequence. */
  public A232463() {
    super(1, n ->
      Integers.SINGLETON.sum(2, Functions.PRIME_PI.z(n).longValueExact(), k -> ((Z.valueOf(n)
        .subtract(Functions.PRIME.z(k)).add(k).compareTo(Z.TWO) > 0) && Z.valueOf(n)
        .subtract(Functions.PRIME.z(k)).add(k).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
