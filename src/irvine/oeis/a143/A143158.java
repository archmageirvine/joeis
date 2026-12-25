package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A143158 Triangle read by rows, T(n,k) = Sum_{j=k..n} mu(j).
 * @author Gregory Morse
 */
public class A143158 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A143158() {
    super(1, 1, 1, (n, k) -> Integers.SINGLETON.sum(k, n, j -> Functions.MOBIUS.z(j)));
  }
}
