package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A384361 Consecutive internal states of the linear congruential pseudo-random number generator of the HP 48 series calculators when started at 999500333083533.
 * @author Gregory Morse
 */
public class A384361 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A384361() {
    super(1, 1, 0, "999500333083533");
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 1).multiply(2851130928467L).mod(Z.valueOf(10).pow(15));
  }
}
