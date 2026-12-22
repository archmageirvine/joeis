package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A159804 Number of primes q with (2n-1)^2+1 &lt;= q &lt; (2n)^2-(2n-1).
 * @author Gregory Morse
 */
public class A159804 extends LambdaSequence {

  /** Construct the sequence. */
  public A159804() {
    super(1, n ->
      Z.valueOf(n).equals(Z.ONE) ? Z.ONE : Functions.PRIME_PI.z(Z.TWO.multiply(n).pow(2).subtract(Z.TWO
        .multiply(n).subtract(1)).subtract(1)).subtract(Functions.PRIME_PI.z(Z.TWO.multiply(n)
        .subtract(1).pow(2).add(1))));
  }
}
