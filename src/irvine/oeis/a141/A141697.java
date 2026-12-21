package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A141697 T(n,k) = (q*Sum_{j=0..k+1} (-1)^j*binomial(n+1, j)*(k+1-j)^n - p*binomial(n-1, k))/2 where p=12 and q=14.
 * @author Gregory Morse
 */
public class A141697 extends LambdaTable {

  /** Construct the sequence. */
  public A141697() {
    super(1, 1, r -> new Integer[] {0, r - 1}, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(k).add(1).longValueExact(), j -> Z.NEG_ONE.pow(j)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(j))).multiply(Z.valueOf(k)
        .subtract(j).add(1).pow(n))).multiply(7).subtract(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1),
        Z.valueOf(k)).multiply(6)));
  }
}
