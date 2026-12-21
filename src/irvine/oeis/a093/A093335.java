package irvine.oeis.a093;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A093335 a(0) = 1, a(1) = 1 and for n &gt;= 2, a(n) = floor(4 * a(n-2) * a(n-1) / (a(n-2) + a(n-1))).
 * @author Gregory Morse
 */
public class A093335 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A093335() {
    super(0, 2, 0, "1, 1");
  }

  @Override
  protected Z compute(final int n) {
    return new Q(a(n - 2).multiply(4).multiply(a(n - 1)), a(n - 2).add(a(n - 1))).floor();
  }
}
