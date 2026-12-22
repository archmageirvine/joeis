package irvine.oeis.a155;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A155167 (L)-sieve transform of A004767 = {3,7,11,15,...,4n-1,...}.
 * @author Gregory Morse
 */
public class A155167 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A155167() {
    super(1, 1, 0, "1");
  }

  @Override
  protected Z compute(final int n) {
    return new Q(a(n - 1).multiply(4).add(3), 3).floor();
  }
}
