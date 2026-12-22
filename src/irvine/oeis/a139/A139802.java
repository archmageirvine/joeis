package irvine.oeis.a139;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A139802 a(1)=1, a(2)=2, a(n)=n^a(n-2).
 * @author Gregory Morse
 */
public class A139802 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A139802() {
    super(1, 2, 0, "1, 2");
  }

  @Override
  protected Z compute(final int n) {
    final Q value = new Q(Z.valueOf(n)).pow(a(n - 2).longValueExact());
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral recurrence term");
    }
    return value.num();
  }
}
