package irvine.oeis.a088;

import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A088177 a(1)=1, a(2)=1; for n&gt;2, a(n) is the smallest positive integer such that the products a(i)*a(i+1), i=1..n-1, are all distinct.
 * @author Gregory Morse
 */
public class A088177 extends Sequence1 {

  private static final int BLOCK_BITS = 16;
  private static final int BLOCK_MASK = (1 << BLOCK_BITS) - 1;
  private final BitSet[] mProducts = new BitSet[1 << (31 - BLOCK_BITS)];
  private final Set<Z> mLargeProducts = new HashSet<>();
  private final Map<Z, Z> mCandidates = new HashMap<>();
  private Z mPrevious;

  private boolean use(final Z product) {
    if (product.bitLength() > 31) {
      return mLargeProducts.add(product);
    }
    final int value = product.intValue();
    final int block = value >>> BLOCK_BITS;
    if (mProducts[block] == null) {
      mProducts[block] = new BitSet();
    }
    final BitSet used = mProducts[block];
    final int bit = value & BLOCK_MASK;
    if (used.get(bit)) {
      return false;
    }
    used.set(bit);
    return true;
  }

  @Override
  public Z next() {
    if (mPrevious == null) {
      mPrevious = Z.ONE;
      return mPrevious;
    }
    // Products already used with this factor can never become available.
    Z k = mCandidates.getOrDefault(mPrevious, Z.ONE);
    while (!use(mPrevious.multiply(k))) {
      k = k.add(1);
    }
    mCandidates.put(mPrevious, k.add(1));
    mPrevious = k;
    return k;
  }
}
