package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A176259 Triangle, T(n, k) = Fibonacci(k+1) + Fibonacci(n-k+1) - Fibonacci(n+1), read by rows.
 * @author Gregory Morse
 */
public class A176259 extends LambdaTable {

  /** Construct the sequence. */
  public A176259() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Functions.FIBONACCI.z(Z.valueOf(k).add(1)).add(Functions.FIBONACCI.z(Z.valueOf(n).subtract(k)
        .add(1))).subtract(Functions.FIBONACCI.z(Z.valueOf(n).add(1))));
  }
}
