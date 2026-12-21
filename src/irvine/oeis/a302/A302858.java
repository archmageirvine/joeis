package irvine.oeis.a302;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A302858 -3x + 1 sequence beginning at 13.
 * @author Gregory Morse
 */
public class A302858 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A302858() {
    super(0, 1, 0, "13");
  }

  @Override
  protected Z compute(final int n) {
    final Q value = a(n - 1).isEven() ? new Q(a(n - 1), 2) : new Q(a(n - 1).multiply(-3).add(1));
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral recurrence term");
    }
    return value.num();
  }
}
