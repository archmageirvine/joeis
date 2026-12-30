package irvine.oeis.a386;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A386408 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where A(n,k) = Sum_{j=0..n} k^j * binomial(n,j) * Catalan(j+1).
 * @author Gregory Morse
 */
public class A386408 extends LambdaArray {

  /** Construct the sequence. */
  public A386408() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, n, j -> Binomial.binomial(n, j)
      .multiply(Z.valueOf(k).pow(j)).multiply(Functions.CATALAN.z(j + 1))));
  }
}
