package irvine.oeis.a191;

import irvine.math.function.Functions;
import irvine.oeis.gf.InverseExponentialMoments;

/**
 * A191505 G.f.: 1 = Sum_{n&gt;=0} a(n)*exp(-n!*x)*x^n/n!.
 * @author Gregory Morse
 */
public class A191505 extends InverseExponentialMoments {

  /** Construct the sequence. */
  public A191505() {
    super(Functions.FACTORIAL::z, false);
  }
}
