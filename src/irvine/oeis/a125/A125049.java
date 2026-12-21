package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A125049 a(1) = 1. If a(n) is prime, a(n+1) = 2*a(n); otherwise, a(n+1) = 2*a(n) + 1.
 * @author Gregory Morse
 */
public class A125049 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A125049() {
    super(1, 1, 0, "1");
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 1).isProbablePrime() ? a(n - 1).multiply(2) : a(n - 1).multiply(2).add(1);
  }
}
