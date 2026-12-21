package irvine.oeis.a371;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A371216 a(0) = 1, a(1) = 1; for n &gt;= 2, a(n) = Min(a(n - 1), a(n - 2)) + GCD(a(n - 1), n - 1).
 * @author Gregory Morse
 */
public class A371216 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A371216() {
    super(0, 2, 0, "1, 1");
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 1).min(a(n - 2)).add(Functions.GCD.z(a(n - 1), Z.valueOf(n).subtract(1)));
  }
}
