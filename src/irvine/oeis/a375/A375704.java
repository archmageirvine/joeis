package irvine.oeis.a375;

import irvine.oeis.transform.NonPowerRunSequence;

/**
 * A375704 Maximum of the n-th maximal run of adjacent (increasing by one at a time) non-perfect-powers.
 * @author Gregory Morse
 */
public class A375704 extends NonPowerRunSequence {

  /** Construct the sequence. */
  public A375704() {
    super(false, Statistic.MAX);
  }
}
