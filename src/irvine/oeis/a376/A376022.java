package irvine.oeis.a376;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A376022 a(1) = 1, for n &gt;= 2, a(n) = -1 + floor((n*a(n - 1)) / (n + a(n - 1))).
 * @author Gregory Morse
 */
public class A376022 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A376022() {
    super(1, 1, 0, "1");
  }

  @Override
  protected Z compute(final int n) {
    return new Q(a(n - 1).multiply(n), a(n - 1).add(n)).floor().add(-1);
  }
}
