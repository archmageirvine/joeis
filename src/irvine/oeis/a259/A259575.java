package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A259575 Reciprocity array of 1; rectangular, read by antidiagonals.
 * @author Gregory Morse
 */
public class A259575 extends LambdaArray {

  /** Construct the sequence. */
  public A259575() {
    super(1, 1, 1, 1, (n, k) -> {
      final long g = Functions.GCD.l(n, k);
      return Z.valueOf(((n - 1L) * (k - 1L) + g - 1) / 2 + g * (1 / g));
    });
  }
}
