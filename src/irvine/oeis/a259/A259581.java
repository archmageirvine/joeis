package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A259581 Reciprocity array of 3; rectangular, read by antidiagonals.
 * @author Gregory Morse
 */
public class A259581 extends LambdaArray {

  /** Construct the sequence. */
  public A259581() {
    super(1, 1, 1, 1, (n, k) -> {
      final long g = Functions.GCD.l(n, k);
      return Z.valueOf(((n - 1L) * (k - 1L) + g - 1) / 2 + g * (3 / g));
    });
  }
}
