package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088752 Let CompositePi(n) = number of composite numbers &lt;= n and PrimePi(n) = number of primes &lt;= n, so that CompositePi(n) + PrimePi(n) = n. Then a(n) = floor(n*(n - PrimePi(n))/(n-1-PrimePi(n-1) + n - 2 - PrimePi(n-2))).
 * @author Gregory Morse
 */
public class A088752 extends LambdaSequence {

  /** Construct the sequence. */
  public A088752() {
    super(3, n ->
      new Q(Z.valueOf(n).subtract(Functions.PRIME_PI.z(n)).multiply(n), Z.valueOf(n).subtract(1)
        .subtract(Functions.PRIME_PI.z(Z.valueOf(n).subtract(1))).add(n).subtract(2)
        .subtract(Functions.PRIME_PI.z(Z.valueOf(n).subtract(2)))).floor());
  }
}
