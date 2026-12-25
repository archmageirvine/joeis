package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A134433 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} in which the last entry of the first increasing run is equal to k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A134433 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A134433() {
    super(1, 1, 1, (n, k) -> ((Z.valueOf(k).compareTo(Z.valueOf(n)) < 0) ? new Q(Integers.SINGLETON.sum(1, Z.valueOf(k).subtract(1).longValueExact(), j -> Functions.FACTORIAL.z(Z.valueOf(n).subtract(j).subtract(1)).multiply(Z.valueOf(k).subtract(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(k).subtract(1), Z.valueOf(j).subtract(1))))) : new Q(Functions.FACTORIAL.z(Z.valueOf(n).subtract(1))).multiply(Rationals.SINGLETON.sum(0, Z.valueOf(n).subtract(1).longValueExact(), j -> new Q(1, Functions.FACTORIAL.z(j))))).toZ());
  }
}
