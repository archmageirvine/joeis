package irvine.oeis.a277;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A277884 a(n) = A277814(A277826(n)).
 * @author Gregory Morse
 */
public class A277884 extends Sequence0 {

  private final Map<Long, Long> mMap = new HashMap<>();
  private long mN = 0;

  @Override
  public Z next() {
    final long n = mN++;
    final long key = A277710.value(n);
    return Z.valueOf(mMap.computeIfAbsent(key, k -> (long) mMap.size()));
  }
}
