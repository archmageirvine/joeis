package irvine.oeis;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Count words for which the scores of consecutive windows can be signed to sum to zero.
 * @author Gregory Morse
 */
public class SignedWindowSum extends Sequence1 {

  /** Scores on adjacent pairs or triples. */
  public enum Score {
    /** Absolute difference. */
    DIFFERENCE,
    /** Squared difference. */
    SQUARE,
    /** Cubed absolute difference. */
    CUBE,
    /** Smaller entry. */
    MIN,
    /** Larger entry. */
    MAX,
    /** Absolute second difference. */
    SECOND,
    /** Squared second difference. */
    SECOND_SQUARE,
    /** Distance from the maximum to the median. */
    UPPER_GAP,
    /** Maximum minus minimum. */
    RANGE,
    /** Median. */
    MEDIAN,
    /** Absolute difference of the two gaps in sorted order. */
    DEVIATION;

    boolean triple() {
      return this == SECOND || this == SECOND_SQUARE || this == UPPER_GAP || this == RANGE || this == MEDIAN || this == DEVIATION;
    }

    int weight(final int a, final int b, final int c) {
      final int d = Math.abs(b - c);
      final int s = a - 2 * b + c;
      switch (this) {
        case DIFFERENCE:
          return d;
        case SQUARE:
          return Math.multiplyExact(d, d);
        case CUBE:
          return Math.multiplyExact(Math.multiplyExact(d, d), d);
        case MIN:
          return Math.min(b, c);
        case MAX:
          return Math.max(b, c);
        case SECOND:
          return Math.abs(s);
        case SECOND_SQUARE:
          return Math.multiplyExact(s, s);
        default:
          final int hi = Math.max(a, Math.max(b, c));
          final int lo = Math.min(a, Math.min(b, c));
          final int mid = a + b + c - hi - lo;
          switch (this) {
            case MEDIAN:
              return mid;
            case RANGE:
              return hi - lo;
            case UPPER_GAP:
              return hi - mid;
            default:
              return Math.abs(hi - 2 * mid + lo);
          }
      }
    }
  }

  private final int mBase;
  private final int mTails;
  private final int[][] mWeight;
  private final int mMax;
  private Map<BigInteger, Z[]> mStates = new HashMap<>();

  /**
   * Construct the sequence.
   * @param largest largest permitted letter
   * @param score window score
   */
  public SignedWindowSum(final int largest, final Score score) {
    mBase = largest + 1;
    mTails = score.triple() ? Math.multiplyExact(mBase, mBase) : mBase;
    mWeight = new int[mTails][mBase];
    int max = 0;
    for (int i = 0; i < mTails; ++i) {
      for (int j = 0; j < mBase; ++j) {
        mWeight[i][j] = score.weight(i / mBase, i % mBase, j);
        max = Math.max(max, mWeight[i][j]);
      }
    }
    mMax = max;
    final Z[] counts = new Z[mTails];
    Arrays.fill(counts, Z.ONE);
    mStates.put(BigInteger.ONE, counts);
  }

  // Bit i means signed sum 2*i-total is attainable, where total is the sum of scores.
  // Once all sums of the right parity in [-max,max] occur, only parity matters:
  // for any new target t in that interval, one of t+w and t-w is again inside it.
  private BigInteger extend(final BigInteger bits, final int w) {
    if (bits.signum() < 0) {
      return bits.xor(BigInteger.valueOf(w & 1));
    }
    final BigInteger next = bits.or(bits.shiftLeft(w));
    final int total = next.bitLength() - 1;
    if (total >= mMax) {
      final int start = (total - mMax + 1) / 2;
      if (next.shiftRight(start).not().getLowestSetBit() > total - 2 * start) {
        return BigInteger.valueOf(-1 - (total & 1));
      }
    }
    return next;
  }

  @Override
  public Z next() {
    final Map<BigInteger, Z[]> states = new HashMap<>();
    for (final Map.Entry<BigInteger, Z[]> e : mStates.entrySet()) {
      final Z[][] dest = new Z[mMax + 1][];
      for (int i = 0; i < mTails; ++i) {
        final Z count = e.getValue()[i];
        if (count != null) {
          for (int j = 0; j < mBase; ++j) {
            final int w = mWeight[i][j];
            if (dest[w] == null) {
              dest[w] = states.computeIfAbsent(extend(e.getKey(), w), k -> new Z[mTails]);
            }
            final int t = (i * mBase + j) % mTails;
            dest[w][t] = dest[w][t] == null ? count : dest[w][t].add(count);
          }
        }
      }
    }
    mStates = states;
    Z sum = Z.ZERO;
    for (final Map.Entry<BigInteger, Z[]> e : states.entrySet()) {
      final BigInteger bits = e.getKey();
      final int n = bits.bitLength() - 1;
      if (bits.signum() < 0 ? bits.testBit(0) : (n & 1) == 0 && bits.testBit(n / 2)) {
        for (final Z count : e.getValue()) {
          if (count != null) {
            sum = sum.add(count);
          }
        }
      }
    }
    return sum;
  }
}
