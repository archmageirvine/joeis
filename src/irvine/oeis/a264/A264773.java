package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A264773 Triangle T(n,k) = binomial(4*n - 3*k, 3*n - 2*k), 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A264773 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A264773() {
    super(0, 0, 0, (n, k) -> Functions.BINOMIAL.z(Z.FOUR.multiply(n).subtract(Z.THREE.multiply(k)), Z.THREE.multiply(n).subtract(Z.TWO.multiply(k))));
  }
}
