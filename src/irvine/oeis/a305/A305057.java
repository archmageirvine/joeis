package irvine.oeis.a305;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A305057 -5x + 1 sequence starting at 5.
 * @author Gregory Morse
 */
public class A305057 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A305057() {
    super(0, 1, 0, "5");
  }

  @Override
  protected Z compute(final int n) {
    final Q value = a(n - 1).isEven() ? new Q(a(n - 1), 2) : new Q(a(n - 1).multiply(-5).add(1));
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral recurrence term");
    }
    return value.num();
  }
}
