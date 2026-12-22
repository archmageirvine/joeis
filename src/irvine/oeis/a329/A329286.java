package irvine.oeis.a329;

import irvine.oeis.cons.NormalQuantileSequence;

/**
 * A329286 Decimal expansion of the quantile z_0.9999 of the standard normal distribution.
 * @author Gregory Morse
 */
public class A329286 extends NormalQuantileSequence {

  /** Construct the sequence. */
  public A329286() {
    super(1, 9999, 10000);
  }
}
