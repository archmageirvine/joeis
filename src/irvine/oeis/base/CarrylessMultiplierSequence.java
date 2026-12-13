package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * List k for which ordinary multiplication by a fixed odd constant agrees with a carryless product.
 * @author Gregory Morse
 */
public class CarrylessMultiplierSequence extends Sequence1 {

  private static final class Automaton {
    private final int[][] mNext;
    private final List<boolean[]> mGood = new ArrayList<>();

    private Automaton(final int multiplier, final int q) {
      final int width = Integer.highestOneBit(q);
      final int mask = width - 1;
      final int states = Math.multiplyExact(multiplier, width);
      mNext = new int[2][states];
      // Read low bits first: retain the ordinary carry and the preceding
      // deg(q) input bits, with the most recent bit at the low end.
      for (int s = 0; s < states; ++s) {
        final int carry = s / width;
        final int history = s & mask;
        final int parity = Integer.bitCount(history & (q >>> 1)) & 1;
        for (int b = 0; b < 2; ++b) {
          final int u = carry + multiplier * b;
          mNext[b][s] = (u & 1) == (b ^ parity) ? (u >>> 1) * width + (((history << 1) | b) & mask) : -1;
        }
      }
      // After the most significant input bit, flush zero bits until both
      // the carry and the history vanish, or the two products disagree.
      final boolean[] tail = new boolean[states];
      tail[0] = true;
      for (int s = 1; s < states; ++s) {
        int t = s;
        while (t > 0) {
          t = mNext[0][t];
        }
        tail[s] = t == 0;
      }
      mGood.add(tail);
      final boolean[] last = new boolean[states];
      for (int s = 0; s < states; ++s) {
        final int t = mNext[1][s];
        last[s] = t >= 0 && tail[t];
      }
      mGood.add(last);
    }

    private void extend(final int bits) {
      while (mGood.size() <= bits) {
        final boolean[] prev = mGood.get(mGood.size() - 1);
        final boolean[] ok = new boolean[prev.length];
        for (int s = 0; s < ok.length; ++s) {
          final int u = mNext[0][s];
          final int v = mNext[1][s];
          ok[s] = (u >= 0 && prev[u]) || (v >= 0 && prev[v]);
        }
        mGood.add(ok);
      }
    }

    private void collect(final int s, final int pos, final int remaining, final Z word, final boolean odd,
                         final List<Z> out) {
      if (remaining == 1) {
        out.add(word.setBit(pos));
      } else {
        final boolean[] good = mGood.get(remaining - 1);
        for (int b = pos == 0 && odd ? 1 : 0; b < 2; ++b) {
          final int t = mNext[b][s];
          if (t >= 0 && good[t]) {
            collect(t, pos + 1, remaining - 1, b == 0 ? word : word.setBit(pos), odd, out);
          }
        }
      }
    }

    private void collect(final int bits, final boolean odd, final List<Z> out) {
      extend(bits);
      if (mGood.get(bits)[0]) {
        collect(0, 0, bits, Z.ZERO, odd, out);
      }
    }
  }

  private final List<Automaton> mAutomata = new ArrayList<>();
  private final List<Z> mValues = new ArrayList<>();
  private final boolean mOdd;
  private int mLength = 0;
  private int mIndex = 0;

  /**
   * Construct the sequence.
   * @param multiplier positive odd ordinary multiplier
   * @param q positive odd carryless multiplier, or 0 to allow any quotient
   * @param odd whether to restrict k to odd numbers
   */
  protected CarrylessMultiplierSequence(final int multiplier, final int q, final boolean odd) {
    if (multiplier <= 0 || (multiplier & 1) == 0 || q < 0 || (q != 0 && (q & 1) == 0)) {
      throw new IllegalArgumentException();
    }
    mOdd = odd;
    if (!odd) {
      mValues.add(Z.ZERO);
    }
    if (q != 0) {
      mAutomata.add(new Automaton(multiplier, q));
    } else {
      // The product bit length is between the sum of the factor lengths
      // minus one and that sum. Carryless division is unique for k != 0.
      // Since multiplier is odd, the quotient has constant coefficient 1.
      final int low = Integer.highestOneBit(multiplier);
      final int high = Math.multiplyExact(low, 4);
      for (int m = low | 1; m < high; m += 2) {
        mAutomata.add(new Automaton(multiplier, m));
      }
    }
  }

  @Override
  public Z next() {
    while (mIndex == mValues.size()) {
      mValues.clear();
      mIndex = 0;
      ++mLength;
      for (final Automaton automaton : mAutomata) {
        automaton.collect(mLength, mOdd, mValues);
      }
      Collections.sort(mValues);
    }
    return mValues.get(mIndex++);
  }
}
