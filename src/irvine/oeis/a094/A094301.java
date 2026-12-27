package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A094301 a(0)=0, a(1)=1, a(2)=2; for n&gt;2, a(n) = a(n-1) - a(n-2) + a(n-3)^2.
 * @author Gregory Morse
 */
public class A094301 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A094301() {
    super(0, 3, 0, "0, 1, 2");
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 1).subtract(a(n - 2)).add(a(n - 3).square());
  }
}
