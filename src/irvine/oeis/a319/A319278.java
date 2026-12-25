package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A319278 Square array sigma_k(n) read down antidiagonals: sum of the k-th powers of the divisors of n.
 * @author Gregory Morse
 */
public class A319278 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A319278() {
    super(1, 1, 1, -1, (n, k) -> Functions.SIGMA.z(k, Z.valueOf(n)));
  }
}
