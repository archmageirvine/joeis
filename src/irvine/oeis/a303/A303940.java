package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.triangle.EulerProductArray;

/**
 * A303940
 * @author Gregory Morse
 */
public class A303940 extends EulerProductArray {

  /** Construct the sequence. */
  public A303940() {
    super(0, (k, j, r) -> excluded(j, k) ? Z.ZERO : Z.ONE);
  }

  private static boolean excluded(final long j, final int k) {
    for (long i = 1; i * (i + k) <= j; ++i) {
      if (i * (i + k) == j) {
        return true;
      }
    }
    return false;
  }
}
