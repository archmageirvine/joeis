package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A305565 Regular triangle where T(n,k) is the number of finite sets of positive integers with least common multiple n and greatest common divisor k.
 * @author Gregory Morse
 */
public class A305565 extends Triangle {

  /** Construct the sequence. */
  public A305565() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return (n + 1) % (k + 1) == 0 ? A305564.count((n + 1) / (k + 1)) : Z.ZERO;
  }
}
