package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaArray;

/**
 * A382742 Square array A(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals downwards, where A(n,k) = n! * k! * [x^n * y^k] (1/4) * (1 / (exp(x) + exp(y) - exp(x+y))^4 - 1).
 * @author Gregory Morse
 */
public class A382742 extends LambdaArray {

  /** Construct the sequence. */
  public A382742() {
    super(1, 1, 1, -1, (n, k) -> Integers.SINGLETON.sum(1, Math.min(n, k), j ->
      Functions.FACTORIAL.z(j).square().multiply(Binomial.binomial(j + 3, 3))
        .multiply(Functions.STIRLING2.z(n, j)).multiply(Functions.STIRLING2.z(k, j))).divide(4));
  }
}
