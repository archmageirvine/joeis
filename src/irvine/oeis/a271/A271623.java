package irvine.oeis.a271;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A271623 a(0)=7; a(n) = 7*a(n-1) + 1 if a(n-1) is odd, a(n) = a(n-1)/2 otherwise.
 * @author Gregory Morse
 */
public class A271623 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A271623() {
    super(0, 1, 0, "7");
  }

  @Override
  protected Z compute(final int n) {
    final Q value = a(n - 1).isEven() ? new Q(a(n - 1), 2) : new Q(a(n - 1).multiply(7).add(1));
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral recurrence term");
    }
    return value.num();
  }
}
