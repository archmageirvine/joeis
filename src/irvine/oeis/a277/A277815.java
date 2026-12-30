package irvine.oeis.a277;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A277815 a(n) = the largest k &lt; n for which A264977(k) = A264977(n), or 0 if no such k exists.
 * @author Gregory Morse
 */
public class A277815 extends Sequence0 {

  private final Map<Long, Long> mMap = new HashMap<>();
  private long mN = 0;

  @Override
  public Z next() {
    final long n = mN++;
    final long key = A277710.value(n);
    final Long prev = mMap.put(key, n);
    return prev == null ? Z.ZERO : Z.valueOf(prev);
  }
}
