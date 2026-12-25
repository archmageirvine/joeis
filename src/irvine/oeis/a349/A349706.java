package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A349706 Square array T(n,k) = Sum_{j=0..k} binomial(k,j) * j^n for n and k &gt;= 0, read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A349706 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A349706() {
    super(0, 0, 0, 1, (n, k) -> Integers.SINGLETON.sum(0, k, j -> Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j)).multiply(Z.valueOf(j).pow(n))));
  }
}
