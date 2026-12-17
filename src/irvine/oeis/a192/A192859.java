package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicPowerSum;

/**
 * A192859 L.g.f.: Sum_{n&gt;=1} (Sum_{d|n} d*x^d)^n/n = Sum_{n&gt;=1} a(n)*x^n/n.
 * @author Gregory Morse
 */
public class A192859 extends LogarithmicPowerSum {

  /** Construct the sequence. */
  public A192859() {
    super((k, j) -> k % j == 0 ? Z.valueOf(j) : Z.ZERO);
  }
}
