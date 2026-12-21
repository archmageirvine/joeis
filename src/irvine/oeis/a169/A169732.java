package irvine.oeis.a169;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A169732 a(1) = 1000; for n&gt;1, a(n) = a(n-1) - digitsum(a(n-1)).
 * @author Gregory Morse
 */
public class A169732 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A169732() {
    super(1, 1, 0, "1000");
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 1).subtract(Functions.DIGIT_SUM.z(10, a(n - 1)));
  }
}
