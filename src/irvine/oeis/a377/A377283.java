package irvine.oeis.a377;

import irvine.oeis.transform.PerfectPowerGapSequence;

/**
 * A377283 Nonnegative integers k such that either k = 0 or there is a perfect power x in the range prime(k) &lt; x &lt; prime(k+1).
 * @author Gregory Morse
 */
public class A377283 extends PerfectPowerGapSequence {

  /** Construct the sequence. */
  public A377283() {
    super(Mode.PRIME_INDEX);
  }
}
