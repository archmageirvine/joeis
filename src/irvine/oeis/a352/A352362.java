package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A352362 Array read by ascending antidiagonals. T(n, k) = L(k, n) where L are the Lucas polynomials.
 * @author Gregory Morse
 */
public class A352362 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A352362() {
    super(0, 0, 0, 1, (n, k) -> {
      Z a = Z.TWO;
      Z b = Z.valueOf(n);
      for (int j = 0; j < k; ++j) {
        final Z t = b.multiply(n).add(a);
        a = b;
        b = t;
      }
      return a;
    });
  }
}
