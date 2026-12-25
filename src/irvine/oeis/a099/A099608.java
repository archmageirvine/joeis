package irvine.oeis.a099;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A099608 Table of crystal ball sequences for A_n lattices read by antidiagonals.
 * @author Gregory Morse
 */
public class A099608 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A099608() {
    super(0, 0, 0, -1, (n, k) -> Integers.SINGLETON.sum(0, Z.valueOf(n).min(Z.valueOf(k)).longValueExact(), j -> Functions.BINOMIAL.z(Z.valueOf(n).add(j), Z.valueOf(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(j))).multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(j)))));
  }
}
