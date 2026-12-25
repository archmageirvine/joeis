package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A370373 T(n, k) is the total number of non-symmetric peaks in all partitions of n with exactly k blocks, n &gt;= 4, 3 &lt;= k &lt;= n-1.
 * @author Gregory Morse
 */
public class A370373 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A370373() {
    super(4, 4, 3, (n, k) -> Functions.BINOMIAL.z(Z.valueOf(k).subtract(1), Z.TWO).multiply(Functions.STIRLING2.z(Z.valueOf(n).subtract(1), Z.valueOf(k))).add(Integers.SINGLETON.sum(3, k, j -> Functions.BINOMIAL.z(Z.valueOf(j), Z.THREE).multiply(Integers.SINGLETON.sum(3, Z.valueOf(n).subtract(k).longValueExact(), i -> Z.valueOf(j).pow(Z.valueOf(i).subtract(3)).multiply(Functions.STIRLING2.z(Z.valueOf(n).subtract(i), Z.valueOf(k)))))).multiply(2)));
  }
}
