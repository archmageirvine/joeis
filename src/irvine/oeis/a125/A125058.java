package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A125058 A sequence of words over an alphabet of two letters: a(0) = 1, a(1) = 2; a(n+2) = a(n+1)a(n)a(n+1).
 * @author Gregory Morse
 */
public class A125058 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A125058() {
    super(0, 2, 0, "1, 2");
  }

  @Override
  protected Z compute(final int n) {
    return ZUtils.concatenate(0, 2, k -> k == 1 ? a(n - 2) : a(n - 1));
  }
}
