package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a008.A008284;

/**
 * A274383 a(n) is the least m such that A008284(m,n+1) &gt; A008284(m,n).
 * @author Gregory Morse
 */
public class A274383 extends Sequence1 {

  private final A008284 mPartitions = new A008284();
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long m = mN;
    while (mPartitions.a(++m, mN + 1).compareTo(mPartitions.a(m, mN)) <= 0) {
      // Continue.
    }
    return Z.valueOf(m);
  }
}
