package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicPowerSum;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A276749 G.f.: exp( Sum_{n&gt;=1} [Sum_{k&gt;=1} k^(n^2) * x^k]^n / n ), a power series in x with integer coefficients.
 * @author Gregory Morse
 */
public class A276749 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A276749() {
    super(new LogarithmicPowerSum((k, j) -> Z.valueOf(j).pow((long) k * k)));
  }
}
