package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A176276 Worpitzky(n, k)*Harmonic(k), triangle read by rows.
 * @author Gregory Morse
 */
public class A176276 extends LambdaTriangle {

  /** Construct the sequence. */
  public A176276() {
    super(0, A176276::entry);
  }

  static Z entry(final int n, final int k) {
    return Functions.STIRLING2.z(n + 1, k + 1).multiply(Functions.STIRLING1.z(k + 1, 2).abs());
  }
}
