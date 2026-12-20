package irvine.oeis.a138;

import irvine.math.cr.CR;
import irvine.math.cr.Convergents;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A138343 Count of post-period decimal digits up to which the rounded n-th convergent to Pi agrees with the exact value.
 * @author Gregory Morse
 */
public class A138343 extends Sequence0 {

  private final Convergents mC = new Convergents(CR.PI);

  @Override
  public Z next() {
    final Q c = mC.next();
    // Count successive matching levels. Agreement can resume after the first mismatch.
    Z scale = Z.TEN;
    long digits = 0;
    while (c.multiply(scale).round().equals(CR.PI.multiply(scale).round())) {
      scale = scale.multiply(10);
      ++digits;
    }
    return Z.valueOf(digits);
  }
}
