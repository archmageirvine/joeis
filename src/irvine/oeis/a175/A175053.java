package irvine.oeis.a175;

import irvine.oeis.transform.PerfectPowerGapSequence;

/**
 * A175053 Perfect powers (members of A001597) n where the next larger perfect power is not congruent mod 2 to n.
 * @author Gregory Morse
 */
public class A175053 extends PerfectPowerGapSequence {

  /** Construct the sequence. */
  public A175053() {
    super(Mode.PARITY_CHANGE);
  }
}
