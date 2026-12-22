package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A111946 Triangle read by rows: T(n,k) = gcd(Fibonacci(n), Fibonacci(k)), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A111946 extends LambdaTable {

  /** Construct the sequence. */
  public A111946() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> Functions.FIBONACCI.z(Functions.GCD.z(Z.valueOf(n), Z.valueOf(k))));
  }
}
