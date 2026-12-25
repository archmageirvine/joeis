package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.gf.ExponentialMomentSum;

/**
 * A340332 E.g.f.: Sum_{n&gt;=0} x^n * exp(3*2^n*x) / n!.
 * @author Gregory Morse
 */
public class A340332 extends ExponentialMomentSum {

  /** Construct the sequence. */
  public A340332() {
    super(0, 0, k -> k, k -> Z.THREE.shiftLeft(k),
      k -> 1, k -> Z.ONE, true, false);
  }
}
