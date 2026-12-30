package irvine.oeis.a362;

import java.util.HashMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.Pair;

/**
 * A362890 a(1)=a(2)=1. For n&gt;2, a(n) is the number of times that a(n-1) and a(n-2) are adjacent in the sequence thus far (in any order).
 * @author Gregory Morse
 */
public class A362890 extends Sequence1 {

  private final HashMap<Pair<Long, Long>, Long> mCounts = new HashMap<>();
  private long mA = 1;
  private long mB = 1;

  @Override
  public Z next() {
    final long t = mA;
    final long c = mCounts.merge(new Pair<>(Math.min(mA, mB), Math.max(mA, mB)), 1L, Long::sum);
    mA = mB;
    mB = c;
    return Z.valueOf(t);
  }
}
