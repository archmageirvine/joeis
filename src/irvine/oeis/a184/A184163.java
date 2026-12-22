package irvine.oeis.a184;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A184163 a(0)=1, a(1)=1, a(n)=a(n-1)^a(n-2)+1.
 * @author Gregory Morse
 */
public class A184163 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A184163() {
    super(0, 2, 0, "1, 1");
  }

  @Override
  protected Z compute(final int n) {
    final Q value = new Q(a(n - 1)).pow(a(n - 2).longValueExact()).add(1);
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral recurrence term");
    }
    return value.num();
  }
}
