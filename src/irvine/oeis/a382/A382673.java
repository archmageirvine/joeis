package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaArray;

/**
 * A382673 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) = n! * k! * [x^n * y^k] exp(x+y) / (exp(x) + exp(y) - exp(x+y))^3.
 * @author Gregory Morse
 */
public class A382673 extends LambdaArray {

  /** Construct the sequence. */
  public A382673() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, Math.min(n, k), j ->
      Functions.FACTORIAL.z(j).square().multiply(Binomial.binomial(j + 2, 2))
        .multiply(Functions.STIRLING2.z(n + 1, j + 1)).multiply(Functions.STIRLING2.z(k + 1, j + 1))));
  }
}
