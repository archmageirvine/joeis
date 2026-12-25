package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A338036 Triangle T(n,m) = Sum_{k=1..m} C(2*m-k-1,m-k)*C(2*(2*m-k),n-2*m+k), n&gt;0, m&gt;0.
 * @author Gregory Morse
 */
public class A338036 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A338036() {
    super(1, 1, 1, (n, m) -> Integers.SINGLETON.sum(1, m, k -> Functions.BINOMIAL.z(Z.TWO.multiply(m).subtract(k).subtract(1), Z.valueOf(m).subtract(k)).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(m).subtract(k).multiply(2), Z.valueOf(n).subtract(Z.TWO.multiply(m)).add(k)))));
  }
}
