package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaArray;

/**
 * A178923 Rectangular array T(m,k)= StirlingS2(k-1,m-1)*m! (The Coupon Collectors Problem).
 * @author Gregory Morse
 */
public class A178923 extends LambdaArray {

  /** Construct the sequence. */
  public A178923() {
    super(1, 1, 1, -1, (n, k) -> Functions.STIRLING2.z(k - 1, n - 1).multiply(Functions.FACTORIAL.z(n)));
  }
}
