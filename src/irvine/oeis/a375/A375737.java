package irvine.oeis.a375;

import irvine.oeis.transform.NonPowerRunSequence;

/**
 * A375737 Sum of the n-th maximal anti-run of adjacent (increasing by more than one at a time) non-perfect-powers.
 * @author Gregory Morse
 */
public class A375737 extends NonPowerRunSequence {

  /** Construct the sequence. */
  public A375737() {
    super(true, Statistic.SUM);
  }
}
