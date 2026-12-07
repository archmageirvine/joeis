package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaArray;

/**
 * A182073 Square array read by antidiagonals: T(n,k) = n!*k! / (floor(n/2)! * floor(k/2)! * floor((n+k)/2)!).
 * @author Gregory Morse
 */
public class A182073 extends LambdaArray {

  /** Construct the sequence. */
  public A182073() {
    super(0, (n, k) -> Functions.FACTORIAL.z(n).multiply(Functions.FACTORIAL.z(k))
      .divide(Functions.FACTORIAL.z(n / 2).multiply(Functions.FACTORIAL.z(k / 2)).multiply(Functions.FACTORIAL.z(((long) n + k) / 2))));
  }
}
