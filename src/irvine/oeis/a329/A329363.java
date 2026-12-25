package irvine.oeis.a329;

import irvine.math.q.Q;

/**
 * A329363 Decimal expansion of the quantile z_0.999999 of the standard normal distribution.
 * @author Gregory Morse
 */
public class A329363 extends A329287 {

  /** Construct the sequence. */
  public A329363() {
    super(new Q(1, 500000));
  }
}
