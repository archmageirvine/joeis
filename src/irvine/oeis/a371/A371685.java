package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A371685 Triangle read by rows: T(n, k) = n! * Sum_{j=0..n-1} binomial(k - 1, j) / (j + 1).
 * @author Gregory Morse
 */
public class A371685 extends LambdaTriangle {

  /** Construct the sequence. */
  public A371685() {
    super(0, (n, k) -> {
      final Z f = Functions.FACTORIAL.z(n);
      return k == 0 ? Integers.SINGLETON.sum(1, n, j -> ((j & 1) == 1 ? f : f.negate()).divide(j)) : f.divide(k).multiply(Z.ONE.shiftLeft(k).subtract(1));
    });
  }
}
