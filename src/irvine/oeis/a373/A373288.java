package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A373288 T(n, k) is the total number of symmetric peaks in all partitions of n with exactly k blocks, n &gt;= 3, 2 &lt;= k &lt;= n-1.
 * @author Gregory Morse
 */
public class A373288 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A373288() {
    super(3, 3, 2, (n, k) ->
      Z.valueOf(k).subtract(1).multiply(Functions.STIRLING2.z(Z.valueOf(n).subtract(1), Z.valueOf(k)))
        .add(Integers.SINGLETON.sum(2, k, j -> Functions.BINOMIAL.z(Z.valueOf(j), Z.TWO)
        .multiply(Integers.SINGLETON.sum(3, Z.valueOf(n).subtract(k).longValueExact(), i -> Z.valueOf(j)
        .pow(Z.valueOf(i).subtract(3)).multiply(Functions.STIRLING2.z(Z.valueOf(n).subtract(i),
        Z.valueOf(k))))))));
  }
}
