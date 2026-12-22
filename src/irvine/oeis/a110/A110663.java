package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A110663 Triangle read by rows: T(n,k) = Sum_{j=k..n} phi(j) (1&lt;=k&lt;=n), where phi is Euler's totient function.
 * @author Gregory Morse
 */
public class A110663 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A110663() {
    super(1, 1, 1, (n, k) -> Integers.SINGLETON.sum(k, n, j -> Functions.PHI.z(j)));
  }
}
