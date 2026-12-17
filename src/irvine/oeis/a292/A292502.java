package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicPowerSum;

/**
 * A292502 L.g.f.: Sum_{n&gt;=1} [ Sum_{k&gt;=1} (2*k-1)^n * x^k ]^n / n.
 * @author Gregory Morse
 */
public class A292502 extends LogarithmicPowerSum {

  /** Construct the sequence. */
  public A292502() {
    super((k, j) -> Z.valueOf(2L * j - 1).pow(k));
  }
}
