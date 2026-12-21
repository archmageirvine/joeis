package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A117965 Triangle read by rows: T(i,j) = F(i)*F(j)*C(i,j) for 1 &lt;= j &lt;= i, where F(n) is the n-th Fibonacci number and C(n,m) is a binomial coefficient.
 * @author Gregory Morse
 */
public class A117965 extends LambdaTable {

  /** Construct the sequence. */
  public A117965() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Functions.FIBONACCI.z(n).multiply(Functions.FIBONACCI.z(k))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))));
  }
}
