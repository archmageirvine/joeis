package irvine.oeis.a329;

import irvine.oeis.cons.NormalQuantileSequence;

/**
 * A329285 Decimal expansion of the quantile z_0.9995 of the standard normal distribution.
 * @author Gregory Morse
 */
public class A329285 extends NormalQuantileSequence {

  /** Construct the sequence. */
  public A329285() {
    super(1, 1999, 2000);
  }
}
