package irvine.oeis.a375;

import irvine.oeis.transform.NonPowerRunSequence;

/**
 * A375714 Positions of non-successions of consecutive non-perfect-powers. Numbers k such that the k-th non-perfect-power is at least two fewer than the next.
 * @author Gregory Morse
 */
public class A375714 extends NonPowerRunSequence {

  /** Construct the sequence. */
  public A375714() {
    super(false, Statistic.POSITION);
  }
}
