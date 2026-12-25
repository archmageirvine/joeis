package irvine.oeis.a378;

import irvine.oeis.transform.PerfectPowerGapSequence;

/**
 * A378253 Perfect powers p such that there are no other perfect powers between p and the least prime &gt; p.
 * @author Gregory Morse
 */
public class A378253 extends PerfectPowerGapSequence {

  /** Construct the sequence. */
  public A378253() {
    super(Mode.LEFT_POSITIVE);
  }
}
