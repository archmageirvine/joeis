package irvine.oeis.a384;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A384447 Array read by ascending antidiagonals: A(n, k) = gcd(n, k) if n &gt; 0 otherwise 0.
 * @author Gregory Morse
 */
public class A384447 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A384447() {
    super(0, 0, 0, 1, (n, k) ->
      Z.ONE.subtract(Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Z.ZERO)
        .multiply(Functions.GCD.z(Z.valueOf(n), Z.valueOf(k))));
  }
}
