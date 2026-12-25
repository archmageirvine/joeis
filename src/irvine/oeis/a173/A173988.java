package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A173988 Triangle T(n,k) = 2^(k-1)*n*binomial(n-k,2*k-2)/(n-3*k+3) if k&lt;n/3+1, else T(n,k)=1.
 * @author Gregory Morse
 */
public class A173988 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A173988() {
    super(2, 2, 1, 1, n -> Math.floorDiv(n, 2), (n, k) -> ((Z.valueOf(n).subtract(Z.THREE.multiply(k)).add(3).compareTo(Z.ZERO) > 0) ? new Q(Z.ONE.shiftLeft(k).multiply(n).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.TWO.multiply(k).subtract(2))), Z.valueOf(n).subtract(Z.THREE.multiply(k)).add(3)) : new Q(Z.TWO)).divide(2).toZ());
  }
}
