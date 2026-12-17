package irvine.oeis.a019;

import java.util.HashSet;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A019591 Grundy function of game in which each player has to divide precisely one set of coins into two subsets of different sizes.
 * @author Sean A. Irvine
 */
public class A019591 extends CachedSequence {

  /** Construct the sequence. */
  public A019591() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.ZERO;
    }
    final HashSet<Long> s = new HashSet<>();
    for (int k = 1; k < (n + 1) / 2; ++k) {
      s.add(a(k).or(a(n - k)).longValueExact());
    }
    return Z.valueOf(LongUtils.mex(s));
  }
}
