package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A319929 Minimal arithmetic table similar to multiplication with different rules for odd and even products, read by antidiagonals.
 * @author Gregory Morse
 */
public class A319929 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A319929() {
    super(1, 1, 1, 1, (n, k) -> !Z.valueOf(n).mod(Z.TWO).isZero() ? (!Z.valueOf(k).mod(Z.TWO).isZero() ? Z.valueOf(n).add(k).subtract(1) : Z.valueOf(k)) : (!Z.valueOf(k).mod(Z.TWO).isZero() ? Z.valueOf(n) : Z.ZERO));
  }
}
