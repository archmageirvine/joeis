package irvine.oeis.a401;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A401100 a(0) = 1, thereafter a(n+1) = ceiling(5*a(n)/2).
 * @author Gregory Morse
 */
public class A401100 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A401100() {
    super(0, 1, 1, "1");
  }

  @Override
  protected Z compute(final int n) {
    return new Q(a(n).multiply(5), 2).ceiling();
  }
}
