package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A351145 Triangle T(n,m) read by rows: Sum_{k=1..m} binomial(2*n, n+k)*d(k), m&lt;=n, with d(k)=A000005(k).
 * @author Gregory Morse
 */
public class A351145 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A351145() {
    super(1, 1, 1, (n, m) -> Integers.SINGLETON.sum(1, m, k -> Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(n).add(k)).multiply(Functions.SIGMA.z(0, Z.valueOf(k)))));
  }
}
