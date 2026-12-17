package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicPowerSum;

/**
 * A276754 L.g.f.: Sum_{n&gt;=1} [ Sum_{k&gt;=1} k^(2*n) * x^k ]^n / n.
 * @author Gregory Morse
 */
public class A276754 extends LogarithmicPowerSum {

  /** Construct the sequence. */
  public A276754() {
    super((k, j) -> Z.valueOf(j).pow(2L * k));
  }
}
