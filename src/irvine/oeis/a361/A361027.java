package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A361027 Table of generalized de Bruijn's numbers (A006480) read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A361027 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A361027() {
    super(0, 0, 0, 1, (n, k) -> Functions.FACTORIAL.z(3L * n + 3).multiply(Functions.FACTORIAL.z(3L * k))
      .divide(Functions.FACTORIAL.z(n + 1L).multiply(Functions.FACTORIAL.z(k)).multiply(3)
      .multiply(Functions.FACTORIAL.z(n + (long) k + 1).square())));
  }
}
