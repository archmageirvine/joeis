package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A141751 Triangle, read by rows, where T(n,k) = [T(n-1,k-1)*T(n-1,k) + 1]/T(n-2,k-1) for 0&lt;k&lt;n with T(n,n) = 1 for n&gt;=0 and T(n,0) = Fibonacci(2*n-1) for n&gt;=1.
 * @author Gregory Morse
 */
public class A141751 extends LambdaTable {

  /** Construct the sequence. */
  public A141751() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Functions.FIBONACCI.z(Z.valueOf(n).subtract(k).multiply(2)).multiply(k)
        .add(Functions.FIBONACCI.z(Z.valueOf(n).subtract(k).multiply(2).subtract(1))));
  }
}
