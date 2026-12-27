package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A157873 Triangle T(n,m)= binomial(n,2^m) + binomial(n,2^(n - m)) read by rows.
 * @author Gregory Morse
 */
public class A157873 extends LambdaTriangle {

  /** Construct the sequence. */
  public A157873() {
    super(0, (n, k) -> {
      final int bits = Integer.SIZE - Integer.numberOfLeadingZeros(n);
      final Z left = k >= bits ? Z.ZERO : Functions.BINOMIAL.z(n, 1 << k);
      return n - k >= bits ? left : left.add(Functions.BINOMIAL.z(n, 1 << (n - k)));
    });
  }
}
