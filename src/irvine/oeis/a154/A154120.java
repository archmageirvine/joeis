package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A154120 Array read by antidiagonals: T(n,k) = (k+1)^n*(n+k)!.
 * @author Gregory Morse
 */
public class A154120 extends LambdaArray {

  /** Construct the sequence. */
  public A154120() {
    super(0, (n, k) -> Z.valueOf(n + 1L).pow(k).multiply(Functions.FACTORIAL.z((long) n + k)));
  }
}
