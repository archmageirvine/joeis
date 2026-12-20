package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * A005206 Hofstadter G-sequence: a(0) = 0; a(n) = n - a(a(n-1)) for n &gt; 0.
 * @author Sean A. Irvine
 */
public class A005206 extends Sequence0 implements DirectSequence {

  private long mN = -1;

  @Override
  public Z a(final Z n) {
    // G(n) = floor((n + 1) / phi).
    final Z k = n.add(1);
    return k.square().multiply(5).sqrt().subtract(k).divide2();
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
