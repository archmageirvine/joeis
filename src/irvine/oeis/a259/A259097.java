package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A259097 Triangle read by rows: T(n,r) = binomial(n,r)*binomial(2*n-3*r-4,n-2*r-2)/(n-r-1), n &gt;= 2, r = 0..floor(n/2)-1.
 * @author Gregory Morse
 */
public class A259097 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A259097() {
    super(2, 2, 1, 0, n -> Math.toIntExact(Math.floorDiv((long) n - 2, 2)), (n, r) -> new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(r)).multiply(Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(Z.THREE.multiply(r)).subtract(4), Z.valueOf(n).subtract(Z.TWO.multiply(r)).subtract(2))), Z.valueOf(n).subtract(r).subtract(1)).toZ());
  }
}
