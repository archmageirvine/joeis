package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402666 allocated for Alper Ferudun.
 * @author Sean A. Irvine
 */
public class A402666 extends Sequence0 {

  // After Alper Ferudun

  private final ArrayList<Z> mA = new ArrayList<>();
  private final Set<Z> mUsed = new HashSet<>();
  private final Map<Z, Integer> mStamp = new HashMap<>();
  private Z mFirst = Z.ZERO;

  @Override
  public Z next() {
    final int n = mA.size();
    // Mark all forbidden values a(n-s) + s, for positive squares s <= n
    for (int k = 1; k * k <= n; ++k) {
      final int s = k * k;
      mStamp.put(mA.get(n - s).add(Z.valueOf(s)), n);
    }
    // Find the smallest unused, non-forbidden value
    Z m = mFirst;
    while (mUsed.contains(m) || Integer.valueOf(n).equals(mStamp.get(m))) {
      m = m.add(Z.ONE);
    }
    // Record the new term
    mA.add(m);
    mUsed.add(m);
    // Advance the smallest unused value
    while (mUsed.contains(mFirst)) {
      mFirst = mFirst.add(Z.ONE);
    }
    return m;
  }
}
