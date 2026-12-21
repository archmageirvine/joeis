package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A362925 Triangle read by rows: T(n,m), n &gt;= 0, 0 &lt;= m &lt;= n, is number of partitions of the set {1,2,...,n} that have at most one block contained in {1,...,m}.
 * @author Gregory Morse
 */
public class A362925 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A362925() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(k).longValueExact(),
        j -> Functions.STIRLING2.z(Z.valueOf(n).subtract(k), Z.valueOf(j)).multiply(Z.valueOf(j).add(1)
        .pow(k))));
  }
}
