package irvine.oeis.a176;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A176163 a(n) = floor(1/(n-1)^2 * a(n-1)^2), with a(1) = 3.
 * @author Gregory Morse
 */
public class A176163 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A176163() {
    super(1, 1, 0, "3");
  }

  @Override
  protected Z compute(final int n) {
    return new Q(1, Z.valueOf(n).subtract(1).square()).multiply(a(n - 1).square()).floor();
  }
}
