package irvine.oeis.a263;

import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A263047 a(1)=0, a(2)=1, a(3)=2; for n&gt;3, a(n) = a(n-3)*a(n-1) - a(n-2).
 * @author Gregory Morse
 */
public class A263047 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A263047() {
    super(1, 3, 0, "0, 1, 2");
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 3).multiply(a(n - 1)).subtract(a(n - 2));
  }
}
