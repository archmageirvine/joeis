package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A335183 T(n,k) = Sum_{j=1..n} 2^j*binomial(2*n-2*j, n-j)*binomial(n+j, n)*binomial(j, k), triangle read by rows (n &gt;= 0 and 0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A335183 extends LambdaTable {

  /** Construct the sequence. */
  public A335183() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Integers.SINGLETON.sum(1, n, j -> Z.ONE.shiftLeft(j).multiply(Functions.BINOMIAL.z(Z.TWO
        .multiply(n).subtract(Z.TWO.multiply(j)), Z.valueOf(n).subtract(j)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(j), Z.valueOf(n)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(j), Z.valueOf(k)))));
  }
}
