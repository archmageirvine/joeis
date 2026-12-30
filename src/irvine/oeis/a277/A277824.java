package irvine.oeis.a277;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A277824 a(0) = 0; for n &gt;= 1, a(n) = 1 + a(A277815(n)); index of the column where n is located in array A277710.
 * @author Gregory Morse
 */
public class A277824 extends Sequence0 {

  private final Map<Long, Long> mMap = new HashMap<>();
  private long mN = 0;

  @Override
  public Z next() {
    final long n = mN++;
    final long key = A277710.value(n);
    return n == 0 ? Z.ZERO : Z.valueOf(mMap.merge(key, 1L, Long::sum));
  }
}
