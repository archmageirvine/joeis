package irvine.oeis.a037;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A037089 Lexicographically earliest strictly increasing decimal autovarious sequence: a(n) = number of distinct n-digit endings (left-zero-padded) of terms in the sequence.
 * @author Sean A. Irvine
 */
public class A037089 extends Sequence0 {

  private final List<Z> mTerms = new ArrayList<>();
  private final List<TreeSet<Z>> mAllowed = new ArrayList<>();
  private Z mMod = Z.ONE;
  private Z mN = Z.ZERO;

  protected int base() {
    return 10;
  }

  @Override
  public Z next() {
    final TreeSet<Z> endings = new TreeSet<>();
    for (final Z t : mTerms) {
      endings.add(t.mod(mMod));
    }
    mAllowed.add(endings);
    mN = mN.add(1);
    // Once a suffix length is saturated, jump to its next permissible residue.
    for (int k = 0; k < mTerms.size(); ++k) {
      final TreeSet<Z> set = mAllowed.get(k);
      if (mTerms.get(k).equals(Z.valueOf(set.size()))) {
        final Z mod = Z.valueOf(base()).pow(k);
        final Z r = mN.mod(mod);
        final Z next = set.ceiling(r);
        mN = mN.subtract(r).add(next == null ? mod.add(set.first()) : next);
      }
    }
    Z mod = Z.ONE;
    for (final TreeSet<Z> set : mAllowed) {
      set.add(mN.mod(mod));
      mod = mod.multiply(base());
    }
    mMod = mod;
    mTerms.add(mN);
    return mN;
  }
}
