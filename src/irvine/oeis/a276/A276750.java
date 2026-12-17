package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicPowerSum;

/**
 * A276750 L.g.f.: Sum_{n&gt;=1} [ Sum_{k&gt;=1} k^n * x^k ]^n / n.
 * @author Gregory Morse
 */
public class A276750 extends LogarithmicPowerSum {

  /** Construct the sequence. */
  public A276750() {
    super((k, j) -> Z.valueOf(j).pow(k));
  }
}
