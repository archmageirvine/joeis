package irvine.oeis.a220;

import irvine.math.z.Z;
import irvine.oeis.gf.InverseExponentialMoments;

/**
 * A220282 E.g.f.: 1/(1-x) = Sum_{n&gt;=0} a(n) * exp(-n^2*x) * x^n/n!.
 * @author Gregory Morse
 */
public class A220282 extends InverseExponentialMoments {

  /** Construct the sequence. */
  public A220282() {
    super(k -> Z.valueOf(k).square(), true);
  }
}
