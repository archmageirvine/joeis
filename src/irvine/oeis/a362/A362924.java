package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A362924 Triangle read by rows: T(n,m), n &gt;= 1, 1 &lt;= m &lt;= n, is number of partitions of the set {1,2,...,n} that have at most one block contained in {1,...,m}.
 * @author Gregory Morse
 */
public class A362924 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A362924() {
    super(1, 1, 1, (n, m) -> Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(m).longValueExact(), k -> Functions.STIRLING2.z(Z.valueOf(n).subtract(m), Z.valueOf(k)).multiply(Z.valueOf(k).add(1).pow(m))));
  }
}
