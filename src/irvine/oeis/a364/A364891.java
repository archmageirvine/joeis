package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A364891 Triangle read by rows: T(n,k) = (-1)^(k-1)*Sum_{j=0..k-1} (-1)^j*(p(n - j*(2*j + 1)) - p(n - (j + 1)*(2*j + 1))), where p(n) = A000041(n) is the number of partitions of n, and 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A364891 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A364891() {
    super(1, 1, 1, (n, k) ->
      Z.NEG_ONE.pow(Z.valueOf(k).subtract(1)).multiply(Integers.SINGLETON.sum(0, Z.valueOf(k)
        .subtract(1).longValueExact(), j -> Z.NEG_ONE.pow(j).multiply(Functions.PARTITIONS.z(Z.valueOf(n)
        .subtract(Z.TWO.multiply(j).add(1).multiply(j))).subtract(Functions.PARTITIONS.z(Z.valueOf(n)
        .subtract(Z.valueOf(j).add(1).multiply(Z.TWO.multiply(j).add(1)))))))));
  }
}
