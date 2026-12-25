package irvine.oeis.a299;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A299732 a(n) has exactly (a(n) - n) / 2 partitions with exactly (a(n) - n) / 2 prime parts.
 * @author Gregory Morse
 */
public class A299732 extends Sequence0 {
  private final A299731 mCounts = new A299731();
  private long mN = -1;

  @Override
  public Z next() {
    return mCounts.next().multiply2().add(++mN);
  }
}
