package irvine.oeis.a287;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A287330 7*x - 1 Collatz-type sequence starting with a(0) = 11.
 * @author Gregory Morse
 */
public class A287330 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A287330() {
    super(0, 1, 0, "11");
  }

  @Override
  protected Z compute(final int n) {
    final Q value = a(n - 1).isOdd() ? new Q(a(n - 1).multiply(7).subtract(1)) : new Q(a(n - 1), 2);
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral recurrence term");
    }
    return value.num();
  }
}
