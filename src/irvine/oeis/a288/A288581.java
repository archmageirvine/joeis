package irvine.oeis.a288;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A288581 a(0)=1, a(1)=0; thereafter a(n) = 2^Fibonacci(n-1)*a(n-1) + a(n-2).
 * @author Gregory Morse
 */
public class A288581 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A288581() {
    super(0, 2, 0, "1, 0");
  }

  @Override
  protected Z compute(final int n) {
    final Q value = new Q(Z.valueOf(2)).pow(Functions.FIBONACCI.z(Z.valueOf(n).subtract(1)).longValueExact()).multiply(a(n - 1)).add(a(n - 2));
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral recurrence term");
    }
    return value.num();
  }
}
