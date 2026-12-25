package irvine.oeis.a266;

import irvine.math.z.Z;
import irvine.oeis.gf.ExponentialMomentSum;

/**
 * A266211 E.g.f.: Sum_{n&gt;=1} x^(n^2) * exp(n*x^n) / n!.
 * @author Gregory Morse
 */
public class A266211 extends ExponentialMomentSum {

  /** Construct the sequence. */
  public A266211() {
    super(1, 1, k -> k * k, k -> Z.valueOf(k),
      k -> k, k -> Z.ONE, true, false);
  }
}
