package irvine.oeis.a400;

import java.util.BitSet;

import irvine.math.MemoryFunction;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400009 Sprague-Grundy value of the sieve game on {2, ..., n}: a move crosses out a number not yet crossed out together with all its multiples, and the player who makes the last move wins.
 * @author Sean A. Irvine
 */
public class A400009 extends Sequence1 {

  private int mN = 0;
  private final MemoryFunction<BitSet, Integer> mB = new MemoryFunction<>() {
    @Override
    protected Integer compute(final BitSet s) {
      final int size = s.cardinality();
      final boolean[] seen = new boolean[size + 1];
      // Try every possible move.
      for (int x = s.nextSetBit(0); x >= 0; x = s.nextSetBit(x + 1)) {
        final BitSet t = (BitSet) s.clone();
        // Remove all multiples of x.
        for (int y = x; y < s.length(); y += x) {
          t.clear(y);
        }
        final int g = mB.getValue(t);
        if (g < seen.length) {
          seen[g] = true;
        }
      }
      // Minimum excluded value.
      int mex = 0;
      while (seen[mex]) {
        ++mex;
      }
      return mex;
    }
  };

  @Override
  public Z next() {
    ++mN;
    final BitSet s = new BitSet();
    for (int k = 2; k <= mN; ++k) {
      s.set(k);
    }
    return Z.valueOf(mB.getValue(s));
  }
}
