package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A290310 Irregular triangle read by rows. Row n gives the coefficients of the polynomial multiplying the exponential function in the e.g.f. of the (n+1)-th diagonal sequences of triangle A008459 (Pascal squares). T(n,k) for n &gt;= 0 and k = 0..2*n.
 * @author Gregory Morse
 */
public class A290310 extends LambdaTable {

  /** Construct the sequence. */
  public A290310() {
    super(0, 0, r -> new Integer[] {0, 2 * r}, (n, k) ->
      Integers.SINGLETON.sum(0, k, i -> Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(i), Z.valueOf(k)
        .subtract(i)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(i)).square())));
  }
}
