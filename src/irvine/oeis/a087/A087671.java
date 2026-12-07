package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087671 Number of subsets S of {0,1,2,...,n-1} which are idempotent under squaring modulo n, where S*S mod n = {x*y mod n|x,y in S}.
 * @author Sean A. Irvine
 */
public class A087671 extends Sequence1 {

  private int mN = 0;
  private long mCount = 0;

  private boolean check(final Z set) {
    Z t = Z.ZERO;
    for (int j = 0; j < set.bitLength(); ++j) {
      if (set.testBit(j)) {
        for (int k = j; k < set.bitLength(); ++k) {
          if (set.testBit(k)) {
            t = t.setBit((k * j) % mN);
          }
        }
      }
    }
    return t.equals(set);
  }

  private void search(final Z set, final int k) {
    if (k >= mN) {
      if (check(set)) {
        ++mCount;
      }
      return;
    }
    if (set.testBit(k)) {
      // Bit is already set, check validity
      Z t = set;
      t = t.setBit(k);
      boolean ok = true;
      for (int j = 0; j <= k; ++j) {
        if (t.testBit(j)) {
          final int v = (j * k) % mN;
          if (v < k && !t.testBit(v)) {
            ok = false;
            break;
          }
          t = t.setBit(v);
        }
      }
      if (ok) {
        search(t, k + 1);
      }
      return;
    }
    // Try adding k
    Z t = set;
    t = t.setBit(k);
    boolean ok = true;
    for (int j = 0; j <= k; ++j) {
      if (t.testBit(j)) {
        final int v = (j * k) % mN;
        if (v < k && !t.testBit(v)) {
          ok = false;
          break;
        }
        t = t.setBit(v);
      }
    }
    if (ok) {
      search(t, k + 1);
    }
    search(set, k + 1); // leave as is
  }

  @Override
  public Z next() {
    ++mN;
    mCount = 0;
    search(Z.ZERO, 0);
    return Z.valueOf(mCount);
  }
}
