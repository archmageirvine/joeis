package irvine.oeis.a081;

import java.util.HashMap;

import irvine.math.group.ReducedFormSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A081319 Smallest squarefree integer k such that Q(sqrt(-k)) has class number n, or 0 if no such k exists.
 * @author Gregory Morse
 */
public class A081319 extends Sequence1 {

  private static final int BLOCK = 1 << 16;
  private final boolean mEven;
  private final HashMap<Integer, Long> mFirst = new HashMap<>();
  private long mStart = 0;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param even restrict to even discriminants and return their absolute values
   */
  protected A081319(final boolean even) {
    mEven = even;
  }

  /** Construct the sequence. */
  public A081319() {
    this(false);
  }

  private void sieve() {
    final int[] even = ReducedFormSieve.counts(mStart, BLOCK, false);
    final int[] odd = mEven ? null : ReducedFormSieve.counts(mStart, BLOCK, true);
    final boolean[] square = new boolean[BLOCK];
    for (long d = 2; d * d < mStart + BLOCK; ++d) {
      final long s = d * d;
      for (long j = Math.floorMod(-mStart, s); j < BLOCK; j += s) {
        square[(int) j] = true;
      }
    }
    for (int i = 0; i < BLOCK; ++i) {
      if (!square[i]) {
        if ((i & 3) == 3) {
          if (!mEven) {
            mFirst.putIfAbsent(odd[i], mStart + i);
          }
        } else {
          mFirst.putIfAbsent(even[i], mStart + i);
        }
      }
    }
    mStart += BLOCK;
  }

  @Override
  public Z next() {
    mN += mEven ? 2 : 1;
    // Amortize sudden jumps in the search range by sieving ahead
    // periodically. The search below is not bounded by this estimate.
    if (!mEven && (mN & 31) == 0 && mStart < (long) mN * mN) {
      sieve();
    }
    while (!mFirst.containsKey(mN)) {
      sieve();
    }
    final Z k = Z.valueOf(mFirst.get(mN));
    return mEven ? k.multiply(4) : k;
  }
}
