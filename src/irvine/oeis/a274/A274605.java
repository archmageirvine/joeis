package irvine.oeis.a274;

import irvine.oeis.transform.PerfectPowerGapSequence;

/**
 * A274605 Numbers k such that there is no prime between the k-th perfect power and the (k+1)-st perfect power.
 * @author Gregory Morse
 */
public class A274605 extends PerfectPowerGapSequence {

  /** Construct the sequence. */
  public A274605() {
    super(Mode.INDEX_ZERO);
  }
}
