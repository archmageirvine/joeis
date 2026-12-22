package irvine.oeis.a329;

import irvine.oeis.cons.NormalQuantileSequence;

/**
 * A329284 Decimal expansion of the quantile z_0.999 of the standard normal distribution.
 * @author Gregory Morse
 */
public class A329284 extends NormalQuantileSequence {

  /** Construct the sequence. */
  public A329284() {
    super(1, 999, 1000);
  }
}
