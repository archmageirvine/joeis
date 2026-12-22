package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A176155 Regular triangle, T(n, k) = f(n, k) - f(n, 0) + 1, where f(n, k) = Sum_{j=0..k} StirlingS1(n, n-j)*binomial(n,j) + Sum_{j=0..n-k} StirlingS1(n, n-j)*binomial(n, j), read by rows.
 * @author Gregory Morse
 */
public class A176155 extends LambdaTable {

  /** Construct the sequence. */
  public A176155() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Integers.SINGLETON.sum(0, k, j -> Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(n).subtract(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j)))).add(Integers.SINGLETON.sum(0,
        Z.valueOf(n).subtract(k).longValueExact(), j -> Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(n)
        .subtract(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j)))))
        .subtract(Integers.SINGLETON.sum(0, 0, j -> Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(n)
        .subtract(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j))))
        .add(Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(0).longValueExact(),
        j -> Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(n).subtract(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j)))))).add(1));
  }
}
