package irvine.oeis.a046;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.util.Pair;

/**
 * A046671 Nim-values G(3,n) for Sylver coinage.
 * @author Gregory Morse
 */
public class A046671 extends AbstractSequence {

  private final Map<Pair<Integer, Integer>, Integer> mCache = new HashMap<>();
  private int mN = 3;

  /** Construct the sequence. */
  public A046671() {
    super(4);
  }

  // Least generated numbers congruent to 1 and 2 modulo 3. Playing 1 loses.
  private int grundy(final int a, final int b) {
    final Pair<Integer, Integer> key = new Pair<>(a, b);
    final Integer old = mCache.get(key);
    if (old != null) {
      return old;
    }
    final BitSet values = new BitSet();
    for (int k = 4; k < a; k += 3) {
      values.set(grundy(k, Math.min(b, 2 * k)));
    }
    for (int k = 2; k < b; k += 3) {
      values.set(grundy(Math.min(a, 2 * k), k));
    }
    final int res = values.nextClearBit(0);
    mCache.put(key, res);
    return res;
  }

  @Override
  public Z next() {
    // At {3}, 2 leads to value 0. Value 1 occurs only on pairs (3k+1,3k+2):
    // every other nonterminal pair can move to such a pair, but no singleton addition can create one.
    ++mN;
    return Z.valueOf(mN % 3 == 0 ? 1 : mN % 3 == 1 ? grundy(mN, 2 * mN) : grundy(2 * mN, mN));
  }
}
