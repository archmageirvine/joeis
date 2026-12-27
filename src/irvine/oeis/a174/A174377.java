package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A174377 Triangle T(n, k) = n!*q^k/(n-k)! if floor(n/2) &gt; k-1 otherwise n!*q^(n-k)/k!, with q = 3, read by rows.
 * @author Gregory Morse
 */
public class A174377 extends LambdaTriangle {

  /** Construct the sequence. */
  public A174377() {
    super(0, (n, k) -> {
      final int j = Math.min(k, n - k);
      return Functions.FALLING_FACTORIAL.z(n, j).multiply(Z.valueOf(3).pow(j));
    });
  }
}
