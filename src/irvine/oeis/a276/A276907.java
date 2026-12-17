package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.gf.LogarithmicPowerSum;

/**
 * A276907 L.g.f.: Sum_{n&gt;=1} [ Sum_{k&gt;=1} k^n * x^(2*k-1) ]^n / n.
 * @author Gregory Morse
 */
public class A276907 extends LogarithmicPowerSum {

  /** Construct the sequence. */
  public A276907() {
    super((k, j) -> (j & 1) == 1 ? Z.valueOf((j + 1L) / 2).pow(k) : Z.ZERO);
  }
}
