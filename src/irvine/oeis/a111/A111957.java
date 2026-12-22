package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTable;

/**
 * A111957 Triangle read by rows: T(n,k) = gcd(Fibonacci(n), Lucas(k)), 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A111957 extends LambdaTable {

  /** Construct the sequence. */
  public A111957() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> Functions.GCD.z(Functions.FIBONACCI.z(n), Functions.LUCAS.z(k)));
  }
}
