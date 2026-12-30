package irvine.oeis.a277;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A277826 a(n) = the least k for which A264977(k) = A264977(n).
 * @author Gregory Morse
 */
public class A277826 extends Sequence0 {

  private final Map<Long, Long> mMap = new HashMap<>();
  private long mN = 0;

  @Override
  public Z next() {
    final long n = mN++;
    final long key = A277710.value(n);
    return Z.valueOf(mMap.computeIfAbsent(key, k -> n));
  }
}
