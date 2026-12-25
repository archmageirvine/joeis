package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Lengths under greedy, non-overlapping binary pair replacements.
 * @author Gregory Morse
 */
public class BinaryPairRewrite extends AbstractSequence {

  private static final int BLOCK_BITS = 16;
  private static final int BLOCK_MASK = (1 << BLOCK_BITS) - 1;
  private static final int LENGTH_SHIFT = 34;
  private static final int STATE_SHIFT = LENGTH_SHIFT + 6;
  private static final long PAYLOAD = (1L << LENGTH_SHIFT) - 1;
  private final long[] mRules = new long[4];
  private final long[] mTransitions = new long[3 << BLOCK_BITS];
  private long[] mWord = new long[1];
  private long mLength = 2;
  private boolean mFirst = true;

  /**
   * Construct the length sequence for the initial word 00.
   * @param offset sequence offset
   * @param r00 replacement of 00, or null if unmatched
   * @param r01 replacement of 01, or null if unmatched
   * @param r10 replacement of 10, or null if unmatched
   */
  protected BinaryPairRewrite(final int offset, final String r00, final String r01, final String r10) {
    super(offset);
    mRules[0] = literal(r00);
    mRules[1] = literal(r01);
    mRules[2] = literal(r10);
    for (int p = 0; p < 3; ++p) {
      for (int k = 0; k <= BLOCK_MASK; ++k) {
        mTransitions[(p << BLOCK_BITS) | k] = transition(k, BLOCK_BITS, p);
      }
    }
  }

  private static long literal(final String word) {
    if (word == null) {
      return 0;
    }
    long result = 0;
    for (int k = 0; k < word.length(); ++k) {
      result |= (long) (word.charAt(k) - '0') << k;
    }
    return result | ((long) word.length() << LENGTH_SHIFT);
  }

  private long transition(final int bits, final int size, int pending) {
    long result = 0;
    int count = 0;
    for (int k = 0; k < size; ++k) {
      final int bit = (bits >>> k) & 1;
      if (pending == 0) {
        pending = bit + 1;
      } else {
        final long rule = mRules[2 * (pending - 1) + bit];
        if (rule == 0) {
          result |= (long) (pending - 1) << count++;
          pending = bit + 1;
        } else {
          result |= (rule & PAYLOAD) << count;
          count += (int) (rule >>> LENGTH_SHIFT);
          pending = 0;
        }
      }
    }
    return result | ((long) count << LENGTH_SHIFT) | ((long) pending << STATE_SHIFT);
  }

  private static long write(final long[] word, final long start, final long encoded) {
    final int count = (int) (encoded >>> LENGTH_SHIFT) & 63;
    if (count != 0) {
      final long bits = encoded & PAYLOAD;
      final int k = (int) (start >>> 6);
      final int shift = (int) start & 63;
      word[k] |= bits << shift;
      if (shift + count > Long.SIZE) {
        word[k + 1] |= bits >>> (Long.SIZE - shift);
      }
    }
    return start + count;
  }

  private void advance() {
    final long bound = Math.addExact(Math.multiplyExact(mLength, 2), 63);
    final long[] next = new long[Math.toIntExact(bound >>> 6)];
    long out = 0;
    int pending = 0;
    for (long from = 0; from < mLength; from += BLOCK_BITS) {
      final int bits = (int) (mWord[(int) (from >>> 6)] >>> ((int) from & 63)) & BLOCK_MASK;
      final int size = (int) Math.min(BLOCK_BITS, mLength - from);
      final long encoded = size == BLOCK_BITS ? mTransitions[(pending << BLOCK_BITS) | bits] : transition(bits, size, pending);
      out = write(next, out, encoded);
      pending = (int) (encoded >>> STATE_SHIFT);
    }
    if (pending != 0) {
      out = write(next, out, (1L << LENGTH_SHIFT) | (pending - 1));
    }
    mWord = next;
    mLength = out;
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
    } else {
      advance();
    }
    return Z.valueOf(mLength);
  }
}
