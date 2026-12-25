package irvine.oeis.a375;

import irvine.oeis.transform.NonPowerRunSequence;

/**
 * A375736 Length of the n-th maximal anti-run of adjacent (increasing by more than one at a time) non-perfect-powers.
 * @author Gregory Morse
 */
public class A375736 extends NonPowerRunSequence {

  /** Construct the sequence. */
  public A375736() {
    super(true, Statistic.LENGTH);
  }
}
