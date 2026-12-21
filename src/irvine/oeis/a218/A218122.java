package irvine.oeis.a218;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A218122 a(0)=1, a(1)=1, a(2)=1; thereafter a(n)=a(n-2)^a(n-1)+a(n-3).
 * @author Gregory Morse
 */
public class A218122 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A218122() {
    super(0, 3, 0, "1, 1, 1");
  }

  @Override
  protected Z compute(final int n) {
    final Q value = new Q(a(n - 2)).pow(a(n - 1).longValueExact()).add(a(n - 3));
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral recurrence term");
    }
    return value.num();
  }
}
