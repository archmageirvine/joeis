package irvine.oeis.a046;

import java.util.TreeSet;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A046695 Sprague-Grundy values for the game Couples-are-Forever (and for octal games .6, .601, .61, .611, .62, .621, .63, .631).
 * @author Sean A. Irvine
 */
public class A046695 extends CachedSequence {

  /** Construct the sequence. */
  public A046695() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 1) {
      return Z.ZERO;
    }
    final TreeSet<Long> s = new TreeSet<>();
    for (int k = 1; k <= (n + 1) / 2; ++k) {
      s.add(a(k - 1).longValueExact() ^ a(n - k).longValueExact());
    }
    return Z.valueOf(LongUtils.mex(s));
  }
}
