package irvine.oeis.a362;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A362847 Triangle read by rows, T(n, k) = 4^k * Gamma(n + k + 1/2) / Gamma(n - k + 1/2).
 * @author Gregory Morse
 */
public class A362847 extends LambdaTriangle {

  /** Construct the sequence. */
  public A362847() {
    super(0, (n, k) -> Integers.SINGLETON.product(n - k, n + k - 1, j -> Z.valueOf(2 * j + 1)));
  }
}
