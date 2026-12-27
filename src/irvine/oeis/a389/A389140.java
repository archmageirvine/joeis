package irvine.oeis.a389;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A389140 Smallest final number reachable by successively dividing a substring of digits of n by 2.
 * @author Gregory Morse
 */
public class A389140 extends Sequence1 implements DirectSequence {

  private final Map<Z, Z> mCache = new HashMap<>();
  private long mN = 0;

  static Set<Z> moves(final Z n, final boolean reverse) {
    final Set<Z> res = new HashSet<>();
    final String s = n.toString();
    for (int i = 0; i < s.length(); ++i) {
      if (s.charAt(i) != '0') {
        for (int j = i + 1; j <= s.length(); ++j) {
          final Z v = new Z(s.substring(i, j));
          if (reverse || v.isEven()) {
            res.add(new Z(s.substring(0, i) + (reverse ? v.multiply2() : v.divide2()) + s.substring(j)));
          }
        }
      }
    }
    return res;
  }

  @Override
  public Z a(final Z n) {
    final Z cached = mCache.get(n);
    if (cached != null) {
      return cached;
    }
    Z min = n;
    for (final Z v : moves(n, false)) {
      min = min.min(a(v));
      if (min.equals(Z.ONE)) {
        break;
      }
    }
    mCache.put(n, min);
    return min;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
