package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176121 Triangle, read by rows, T(n,k) = binomial(n+k+1, n+1) * Sum_{j=0..k} j!*binomial(n,j)*binomial(k, j).
 * @author Gregory Morse
 */
public class A176121 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176121() {
    super(0, 0, 0, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(n).add(k).add(1), Z.valueOf(n).add(1))
        .multiply(Integers.SINGLETON.sum(0, k, j -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j))).multiply(Functions.FACTORIAL.z(j)))));
  }
}
