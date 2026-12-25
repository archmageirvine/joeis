package irvine.oeis.a375;

import irvine.oeis.transform.NonPowerRunSequence;

/**
 * A375703 Minimum of the n-th maximal run of adjacent (increasing by one at a time) non-perfect-powers.
 * @author Gregory Morse
 */
public class A375703 extends NonPowerRunSequence {

  /** Construct the sequence. */
  public A375703() {
    super(false, Statistic.MIN);
  }
}
