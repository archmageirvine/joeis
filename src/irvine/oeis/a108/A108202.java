package irvine.oeis.a108;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a007.A007376;

/**
 * A108202 a(2n) = A007376(n); a(2n+1) = a(n).
 * @author Georg Fischer
 */
public class A108202 extends Sequence0 {

  private final ArrayList<Sequence> mStreams = new ArrayList<>();
  private long mN = 0;

  @Override
  public Z next() {
    // At indices with exactly k trailing ones we read a fresh copy of A007376.
    final int k = Long.numberOfTrailingZeros(~mN++);
    if (k == mStreams.size()) {
      mStreams.add(new A007376());
    }
    return mStreams.get(k).next();
  }
}
