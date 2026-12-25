package irvine.oeis.a378;

import irvine.oeis.transform.PerfectPowerGapSequence;

/**
 * A378374 Perfect powers p such that the interval from the previous perfect power to p contains a unique prime.
 * @author Gregory Morse
 */
public class A378374 extends PerfectPowerGapSequence {

  /** Construct the sequence. */
  public A378374() {
    super(Mode.RIGHT_ONE);
  }
}
