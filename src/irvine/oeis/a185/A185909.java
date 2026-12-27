package irvine.oeis.a185;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A185909 Accumulation array of A185908, by antidiagonals.
 * @author Gregory Morse
 */
public class A185909 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A185909() {
    super(1, 1, 1, -1, (n, k) -> {
      final long m = Math.min(n, k);
      final long max = Math.max(n, k);
      return Z.valueOf(n).multiply(n - 1).multiply(k).divide2().add(Z.valueOf(m).multiply(m + 1).multiply(3 * max + 1 - m).divide(6));
    });
  }
}
