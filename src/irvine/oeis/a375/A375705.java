package irvine.oeis.a375;

import irvine.oeis.transform.NonPowerRunSequence;

/**
 * A375705 Sum of the n-th maximal run of adjacent (increasing by one at a time) non-perfect-powers.
 * @author Gregory Morse
 */
public class A375705 extends NonPowerRunSequence {

  /** Construct the sequence. */
  public A375705() {
    super(false, Statistic.SUM);
  }
}
