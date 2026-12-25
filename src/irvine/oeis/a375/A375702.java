package irvine.oeis.a375;

import irvine.oeis.transform.NonPowerRunSequence;

/**
 * A375702 Length of the n-th maximal run of adjacent (increasing by one at a time) non-perfect-powers.
 * @author Gregory Morse
 */
public class A375702 extends NonPowerRunSequence {

  /** Construct the sequence. */
  public A375702() {
    super(false, Statistic.LENGTH);
  }
}
