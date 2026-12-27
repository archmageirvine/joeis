package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A138045 Triangle read by rows: largest proper divisor of n as a table, ones excluded.
 * @author Gregory Morse
 */
public class A138045 extends Triangle {

  /** Construct the sequence. */
  public A138045() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    final long v = n + 1L;
    final long d = k + 1L;
    return d > 1 && v % d == 0 && v / d == Functions.LPF.l(v) ? Z.valueOf(d) : Z.ZERO;
  }
}
