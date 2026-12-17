package irvine.oeis.a402;

import java.util.HashMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402410 The Swap Right Sequence: start with the positive integers in order; at step n, swap the integers in positions n and n+k where k is the integer as position n+1; the resulting integer in position n is a(n).
 * @author Sean A. Irvine
 */
public class A402410 extends Sequence1 {

  private final HashMap<Long, Long> mA = new HashMap<>();
  private long mN = 0;

  private long get(final long pos) {
    return mA.getOrDefault(pos, pos);
  }

  @Override
  public Z next() {
    ++mN;
    final long k = get(mN + 1);
    final long t = get(mN);
    mA.put(mN, get(mN + k));
    mA.put(mN + k, t);
    return Z.valueOf(mA.remove(mN));
  }
}
