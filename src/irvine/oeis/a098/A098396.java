package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A098396 Number of primes that are not less than prime(n)-Log2(n) and not greater than prime(n)+Log2(n), where Log2=A000523.
 * @author Gregory Morse
 */
public class A098396 extends LambdaSequence {

  /** Construct the sequence. */
  public A098396() {
    super(1, n ->
      Functions.PRIME_PI.z(Functions.PRIME.z(n).add(Z.valueOf(Z.valueOf(n).bitLength()).subtract(1)))
        .subtract(Functions.PRIME_PI.z(Functions.PRIME.z(n).subtract(Z.valueOf(Z.valueOf(n).bitLength())
        .subtract(1)).subtract(1))));
  }
}
