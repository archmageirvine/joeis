package irvine.oeis.a329;

import irvine.oeis.cons.NormalQuantileSequence;

/**
 * A329282 Decimal expansion of the quantile z_0.99 of the standard normal distribution.
 * @author Gregory Morse
 */
public class A329282 extends NormalQuantileSequence {

  /** Construct the sequence. */
  public A329282() {
    super(1, 99, 100);
  }
}
