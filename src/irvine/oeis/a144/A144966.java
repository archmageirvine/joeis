package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A144966 Square array T(n,k) read by antidiagonals up. A055615 interleaved with k-1 zeros in each column. Redheffer type matrix.
 * @author Gregory Morse
 */
public class A144966 extends LambdaArray {

  /** Construct the sequence. */
  public A144966() {
    super(1, 1, 1, 1, (n, k) -> n == 1 ? Z.ONE : n % k == 0 ? Functions.MOBIUS.z(n / k).multiply(n / k) : Z.ZERO);
  }
}
