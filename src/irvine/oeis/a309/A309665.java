package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A309665 a(1)=1; for n &gt; 1, a(n) = a(n-1)/gcd(a(n-1),n) + n + 1.
 * @author Gregory Morse
 */
public class A309665 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A309665() {
    super(1, 1, 0, "1");
  }

  @Override
  protected Z compute(final int n) {
    final Q value = new Q(a(n - 1), Functions.GCD.z(a(n - 1), Z.valueOf(n))).add(n).add(1);
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral recurrence term");
    }
    return value.num();
  }
}
