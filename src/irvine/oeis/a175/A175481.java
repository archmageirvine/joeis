package irvine.oeis.a175;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A175481 a(1)=1 and a(n+1) = Sum_{k=1..n} b(n,a(k)), where b(n,a(k)) is the largest positive integer that, when written in binary, occurs as a substring in both binary n and binary a(k).
 * @author Sean A. Irvine
 */
public class A175481 extends Sequence1 {

  private final ArrayList<String> mBinary = new ArrayList<>();

  private int largestCommon(final String s, final String t) {
    // The longest matching substring starting with 1 gives the largest bit length.
    for (int len = Math.min(s.length(), t.length()); len > 0; --len) {
      int best = 0;
      for (int k = 0; k + len <= s.length(); ++k) {
        if (s.charAt(k) == '1') {
          final String sub = s.substring(k, k + len);
          if (t.contains(sub)) {
            best = Math.max(best, Integer.parseInt(sub, 2));
          }
        }
      }
      if (best != 0) {
        return best;
      }
    }
    return 0;
  }

  @Override
  public Z next() {
    final String s = Integer.toBinaryString(mBinary.size());
    long sum = mBinary.isEmpty() ? 1 : 0;
    for (final String t : mBinary) {
      sum += largestCommon(s, t);
    }
    mBinary.add(Long.toBinaryString(sum));
    return Z.valueOf(sum);
  }
}
