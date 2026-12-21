package irvine.oeis.a140;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A140357 a(1)=1; a(n)=floor(4*a(n-1)*(n-a(n-1)) / n) for n &gt; 1.
 * @author Gregory Morse
 */
public class A140357 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A140357() {
    super(1, 1, 0, "1");
  }

  @Override
  protected Z compute(final int n) {
    return new Q(a(n - 1).multiply(4).multiply(Z.valueOf(n).subtract(a(n - 1))), n).floor();
  }
}
