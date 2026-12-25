package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.gf.ExponentialMomentSum;

/**
 * A217017 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * cosh(n^2*x).
 * @author Gregory Morse
 */
public class A217017 extends ExponentialMomentSum {

  /** Construct the sequence. */
  public A217017() {
    super(0, 0, k -> k, k -> Z.valueOf(k).square(),
      k -> 1, k -> Z.ONE, false, true);
  }
}
