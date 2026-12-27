package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A143142 Square array T(n,k) read by antidiagonals up. Mobius function interleaved with k-1 zeros in each column. Redheffer type matrix.
 * @author Gregory Morse
 */
public class A143142 extends LambdaArray {

  /** Construct the sequence. */
  public A143142() {
    super(1, 1, 1, 1, (n, k) -> n == 1 ? Z.ONE : n % k == 0 ? Functions.MOBIUS.z(n / k) : Z.ZERO);
  }
}
