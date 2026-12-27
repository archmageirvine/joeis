package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A383049 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) is the n-th term of the inverse Stirling transform of j-&gt; (j+1)^k.
 * @author Gregory Morse
 */
public class A383049 extends LambdaTriangle {

  /** Construct the sequence. */
  public A383049() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, k, j -> Functions.STIRLING1.z(k, j).multiply(Z.valueOf(j + 1).pow(n - k))));
  }
}
