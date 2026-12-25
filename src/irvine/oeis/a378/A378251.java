package irvine.oeis.a378;

import irvine.oeis.transform.PerfectPowerGapSequence;

/**
 * A378251 Number of primes between consecutive perfect powers, zeros omitted.
 * @author Gregory Morse
 */
public class A378251 extends PerfectPowerGapSequence {

  /** Construct the sequence. */
  public A378251() {
    super(Mode.POSITIVE_COUNT);
  }
}
