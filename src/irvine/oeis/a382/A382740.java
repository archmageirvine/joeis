package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaArray;

/**
 * A382740 Square array A(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals downwards, where A(n,k) = n! * k! * [x^n * y^k] (1/2) * (1 / (exp(x) + exp(y) - exp(x+y))^2 - 1).
 * @author Gregory Morse
 */
public class A382740 extends LambdaArray {

  /** Construct the sequence. */
  public A382740() {
    super(1, 1, 1, -1, (n, k) -> Integers.SINGLETON.sum(1, Math.min(n, k), j -> Functions.FACTORIAL.z(j)
      .multiply(Functions.FACTORIAL.z(j + 1)).multiply(Functions.STIRLING2.z(n, j)).multiply(Functions.STIRLING2.z(k, j))).divide2());
  }
}
