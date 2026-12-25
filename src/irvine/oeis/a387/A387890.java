package irvine.oeis.a387;

import irvine.oeis.transform.PerfectPowerGapSequence;

/**
 * A387890 First difference of consecutive even perfect powers (no perfect power between them).
 * @author Gregory Morse
 */
public class A387890 extends PerfectPowerGapSequence {

  /** Construct the sequence. */
  public A387890() {
    super(Mode.EVEN_DIFFERENCE);
  }
}
