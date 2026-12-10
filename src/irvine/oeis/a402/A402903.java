package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402903 Reduced abelian complexity of the Thue-Morse word A010060: number of classes of factors of length n, where two factors are equivalent if the words obtained by collapsing each maximal run of equal letters to a single letter are permutations of each other.
 * @author Sean A. Irvine
 */
public class A402903 extends Sequence1 {

  private final List<Integer> mL = new ArrayList<>();
  private final List<Integer> mH = new ArrayList<>();
  private int mN = 0;

  /** Construct the sequence. */
  public A402903() {
    mL.add(0);
    mL.add(0);
    mH.add(0);
    mH.add(1);
  }

  @Override
  public Z next() {
    ++mN;
    final int k = mN - 1;
    if (k >= 2) {
      final int m = k / 2;
      mL.add((k & 1) == 0 ? k - mH.get(m) : k - mH.get(m + 1));
      mH.add(k - mL.get(m));
    }
    final long lo = mL.get(mN - 1) + 1L;
    final long hi = mH.get(mN - 1) + 1L;
    final long len = hi - lo + 1;
    final long odds = (hi + 1) / 2 - lo / 2;
    return Z.valueOf(len + odds);
  }
}
