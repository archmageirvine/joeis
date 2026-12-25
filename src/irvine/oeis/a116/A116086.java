package irvine.oeis.a116;

import irvine.oeis.transform.PerfectPowerGapSequence;

/**
 * A116086 Perfect powers n with no primes between n and the next larger perfect power, which is in A116455.
 * @author Gregory Morse
 */
public class A116086 extends PerfectPowerGapSequence {

  /** Construct the sequence. */
  public A116086() {
    super(Mode.LEFT_ZERO);
  }
}
