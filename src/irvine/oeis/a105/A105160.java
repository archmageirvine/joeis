package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A105160 Triangle T(n,k) = prime(k) times the n-th term of (3, 2, 7, 5, 13, 11,...) of a permutation of the primes.
 * @author Gregory Morse
 */
public class A105160 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A105160() {
    super(1, 1, 1, (n, k) ->
      (Z.valueOf(n).isEven() ? Functions.PRIME.z(Z.valueOf(n)
        .subtract(1)) : Functions.PRIME.z(Z.valueOf(n).add(1))).multiply(Functions.PRIME.z(k)));
  }
}
