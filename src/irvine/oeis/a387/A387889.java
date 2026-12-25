package irvine.oeis.a387;

import irvine.oeis.transform.PerfectPowerGapSequence;

/**
 * A387889 First difference of consecutive odd perfect powers (no perfect power between them).
 * @author Gregory Morse
 */
public class A387889 extends PerfectPowerGapSequence {

  /** Construct the sequence. */
  public A387889() {
    super(Mode.ODD_DIFFERENCE);
  }
}
