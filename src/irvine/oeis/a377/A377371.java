package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A377371 a(n) = k*(a(n-1)+n), k=-1 for prime n, otherwise k=1 (a(1)=1).
 * @author Gregory Morse
 */
public class A377371 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A377371() {
    super(1, 1, 0, 1);
  }

  @Override
  protected Z compute(final int n) {
    final Z v = a(n - 1).add(n);
    return Z.valueOf(n).isProbablePrime() ? v.negate() : v;
  }
}
