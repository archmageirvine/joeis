package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A383341 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) = n! * Sum_{j=0..n} (-k)^(n-j) * binomial(j+k,j)/(n-j)!.
 * @author Gregory Morse
 */
public class A383341 extends LambdaArray {

  /** Construct the sequence. */
  public A383341() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, n, j -> Functions.FALLING_FACTORIAL.z(n, j)
      .multiply(Z.valueOf(-k).pow(n - j)).multiply(Binomial.binomial(j + k, j))));
  }
}
