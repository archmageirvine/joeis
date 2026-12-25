package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.gf.ExponentialMomentSum;

/**
 * A193467 E.g.f.: Sum_{n&gt;=0} x^n * exp(n*(n+1)/2*x).
 * @author Gregory Morse
 */
public class A193467 extends ExponentialMomentSum {

  /** Construct the sequence. */
  public A193467() {
    super(0, 0, k -> k, k -> Z.valueOf(k).multiply(k + 1).divide2(),
      k -> 1, k -> Z.ONE, false, false);
  }
}
