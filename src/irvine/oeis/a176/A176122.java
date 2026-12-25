package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A176122 Triangle, read by rows, T(n,k) = Sum_{j=1..k} binomial(n-1, j-1)*binomial(k, j - 1)*(j-1)!.
 * @author Gregory Morse
 */
public class A176122 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A176122() {
    super(1, 1, 1, (n, k) -> Integers.SINGLETON.sum(1, k, j -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(j).subtract(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j).subtract(1))).multiply(Functions.FACTORIAL.z(Z.valueOf(j).subtract(1)))));
  }
}
