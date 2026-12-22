package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A330806 a(1) = 1; a(2) = 1; for n &gt;= 3, a(n) = a(n-1) / gcd(a(n-1), n-1) + a(n-2) / gcd(a(n-2), n-2).
 * @author Gregory Morse
 */
public class A330806 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A330806() {
    super(1, 2, 0, "1, 1");
  }

  @Override
  protected Z compute(final int n) {
    final Q value = new Q(a(n - 1), Functions.GCD.z(a(n - 1), Z.valueOf(n).subtract(1))).add(new Q(a(n - 2), Functions.GCD.z(a(n - 2), Z.valueOf(n).subtract(2))));
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral recurrence term");
    }
    return value.num();
  }
}
