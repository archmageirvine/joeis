package irvine.oeis.a224;

import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A224909 a(1) = a(2) = 1; a(n) = (a(n-1) + a(n-2)) mod (n - a(n-1)).
 * @author Gregory Morse
 */
public class A224909 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A224909() {
    super(1, 2, 0, "1, 1");
  }

  @Override
  protected Z compute(final int n) {
    return a(n - 1).add(a(n - 2)).mod(Z.valueOf(n).subtract(a(n - 1)));
  }
}
