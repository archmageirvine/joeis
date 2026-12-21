package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403409 Number of distinct (noncongruent) triangles whose vertices are vertices k of the regular n-gon with gcd(k,n) = 1.
 * @author Sean A. Irvine
 */
public class A403409 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    final Set<List<Long>> s = new HashSet<>();
    for (long k = 1; k < mN; ++k) {
      if (Functions.GCD.l(k, mN) == 1) {
        for (long j = 1; j < k; ++j) {
          if (Functions.GCD.l(j, mN) == 1) {
            for (long i = 1; i < j; ++i) {
              if (Functions.GCD.l(i, mN) == 1) {
                final ArrayList<Long> t = new ArrayList<>();
                t.add(j - i);
                t.add(k - j);
                t.add(mN - k + i);
                Collections.sort(t);
                s.add(t);
              }
            }
          }
        }
      }
    }
    return Z.valueOf(s.size());
  }
}
