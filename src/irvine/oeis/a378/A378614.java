package irvine.oeis.a378;

import irvine.oeis.transform.PerfectPowerGapSequence;

/**
 * A378614 Number of composite numbers (A002808) between consecutive perfect powers (A001597), exclusive.
 * @author Gregory Morse
 */
public class A378614 extends PerfectPowerGapSequence {

  /** Construct the sequence. */
  public A378614() {
    super(Mode.COMPOSITE_COUNT);
  }
}
