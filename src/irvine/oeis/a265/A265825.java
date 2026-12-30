package irvine.oeis.a265;

import irvine.oeis.a085.A085964;
import irvine.oeis.cons.GuardedContinuedFractionSequence;

/**
 * A265825 Continued fraction expansion of the prime zeta function at 4.
 * @author Gregory Morse
 */
public class A265825 extends GuardedContinuedFractionSequence {

  /** Construct the sequence. */
  public A265825() {
    super(0, new A085964().getCR());
  }
}
