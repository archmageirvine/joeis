package irvine.oeis.a093;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A093190 Array t read by antidiagonals: number of {112,212}-avoiding words.
 * @author Gregory Morse
 */
public class A093190 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A093190() {
    super(1, 1, 1, 1, (n, k) -> Integers.SINGLETON.sum(0, k, j -> Functions.FACTORIAL.z(j).multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(j).subtract(1)))));
  }
}
