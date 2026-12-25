package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A104001 Triangle T(n,k) read by rows: number of permutations in S_n avoiding all k-length patterns starting with fixed m, 2&lt;k&lt;=n, 1&lt;=m&lt;=k.
 * @author Gregory Morse
 */
public class A104001 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A104001() {
    super(3, 3, 3, (n, k) -> Functions.FACTORIAL.z(k - 1).multiply(Z.valueOf(k - 1).pow(n - k)));
  }
}
