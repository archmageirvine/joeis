package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.a064.A064437;

/**
 * A087805 Partial sums of b(k) where {b(k)}_{k&gt;=0} = lim_{n-&gt;oo} {A080578(k)-2k : k=2^n,2^n+1,2^n+2,...}.
 * @author Gregory Morse
 */
public class A087805 extends A064437 {

  private Z mSum = Z.ZERO;

  /** Construct the sequence. */
  public A087805() {
    // A080578(2^j) = 2^(j+1) for j >= 1, by counting earlier hits.
    // Subtracting these endpoints from consecutive blocks restarts
    // the same membership recurrence at (0,0).
    super(0, 0, 1, 3);
  }

  @Override
  public Z next() {
    mSum = mSum.add(super.next()).subtract(2L * mN);
    return mSum;
  }
}
