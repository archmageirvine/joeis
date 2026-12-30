package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaArray;

/**
 * A382741 Square array A(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals downwards, where A(n,k) = n! * k! * [x^n * y^k] (1/3) * (1 / (exp(x) + exp(y) - exp(x+y))^3 - 1).
 * @author Gregory Morse
 */
public class A382741 extends LambdaArray {

  /** Construct the sequence. */
  public A382741() {
    super(1, 1, 1, -1, (n, k) -> Integers.SINGLETON.sum(1, Math.min(n, k), j ->
      Functions.FACTORIAL.z(j).square().multiply(Binomial.binomial(j + 2, 2))
        .multiply(Functions.STIRLING2.z(n, j)).multiply(Functions.STIRLING2.z(k, j))).divide(3));
  }
}
