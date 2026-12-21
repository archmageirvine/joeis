package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A284061 Triangle read by rows: T(n,k) = pi(prime(k) * prime(n+1)).
 * @author Gregory Morse
 */
public class A284061 extends LambdaTable {

  /** Construct the sequence. */
  public A284061() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Functions.PRIME_PI.z(Functions.PRIME.z(k).multiply(Functions.PRIME.z(Z.valueOf(n).add(1)))));
  }
}
