package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A144694 Initial terms from the linear congruential pseudorandom number generator defined by the recurrence a(n + 1) = a(n) * 7202161 + 1234567 (modulo 277945762500) with a(0) = 0.
 * @author Gregory Morse
 */
public class A144694 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A144694() {
    super(0, 1, 0, "0");
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 1).multiply(7202161).add(1234567).mod(Z.valueOf(277945762500L));
  }
}
