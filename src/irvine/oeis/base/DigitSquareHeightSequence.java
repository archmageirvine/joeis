package irvine.oeis.base;

import java.util.Arrays;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Smallest positive integer at each distance from a specified digit-square attractor.
 * @author Gregory Morse
 */
public class DigitSquareHeightSequence extends Sequence0 {
  private static final Set<Z> UNHAPPY = Set.of(Z.FOUR, Z.valueOf(16), Z.valueOf(37), Z.valueOf(58),
    Z.valueOf(89), Z.valueOf(145), Z.valueOf(42), Z.valueOf(20));
  // The worst remainder modulo 81 can be represented by 80 copies of digit 1.
  private static final int[] DEFICITS = deficits();
  private final Set<Z> mAttractor;
  private Z mPrevious;
  private int mN = -1;

  /**
   * Choose the happy fixed point or the unhappy cycle.
   * @param happy whether to count distance to 1
   */
  protected DigitSquareHeightSequence(final boolean happy) {
    mAttractor = happy ? Set.of(Z.ONE) : UNHAPPY;
    mPrevious = happy ? Z.ONE : Z.FOUR;
  }

  private static int[] deficits() {
    final int[] a = new int[80 * 80 + 1];
    Arrays.fill(a, 1, a.length, a.length);
    for (int k = 1; k < a.length; ++k) {
      for (int d = 1; d < 9; ++d) {
        final int w = 81 - d * d;
        if (w <= k) {
          a[k] = Math.min(a[k], 1 + a[k - w]);
        }
      }
    }
    return a;
  }

  private static final class Word implements Comparable<Word> {
    private final Z mLength;
    private final String mPrefix;

    private Word(final Z length, final String prefix) {
      mLength = length;
      mPrefix = prefix;
    }

    private Z value() {
      final Z prefix = mPrefix.isEmpty() ? Z.ZERO : new Z(mPrefix);
      return prefix.add(1).multiply(Z.TEN.pow(mLength.subtract(mPrefix.length()))).subtract(1);
    }

    @Override
    public int compareTo(final Word other) {
      final int lengthOrder = mLength.compareTo(other.mLength);
      if (lengthOrder != 0) {
        return lengthOrder;
      }
      for (int j = 0; j < Math.min(mPrefix.length(), other.mPrefix.length()); ++j) {
        if (mPrefix.charAt(j) != other.mPrefix.charAt(j)) {
          return Character.compare(mPrefix.charAt(j), other.mPrefix.charAt(j));
        }
      }
      // The unrepresented suffix consists entirely of nines.
      return Integer.compare(other.mPrefix.length(), mPrefix.length());
    }
  }

  private static Word leastPreimage(final Z target) {
    final Z[] division = target.divideAndRemainder(Z.valueOf(81));
    final int remainder = division[1].intValue();
    Z length = remainder == 0 ? division[0] : division[0].add(1);
    int deficit = remainder == 0 ? 0 : 81 - remainder;
    while (length.compareTo(Z.valueOf(DEFICITS[deficit])) < 0 || DEFICITS[deficit] >= DEFICITS.length) {
      length = length.add(1);
      deficit += 81;
    }
    final StringBuilder prefix = new StringBuilder();
    Z slots = length;
    // A smallest preimage cannot contain zero. Greedily choose the
    // smallest next digit that can still complete the required deficit.
    while (deficit > 0) {
      slots = slots.subtract(1);
      for (int d = 1; d < 9; ++d) {
        final int left = deficit - 81 + d * d;
        if (left >= 0 && DEFICITS[left] < DEFICITS.length && slots.compareTo(Z.valueOf(DEFICITS[left])) >= 0) {
          prefix.append(d);
          deficit = left;
          break;
        }
      }
    }
    return new Word(length, prefix.toString());
  }

  private boolean atDistance(Z n, final int distance) {
    for (int j = 0; j <= distance; ++j) {
      if (mAttractor.contains(n)) {
        return j == distance;
      }
      n = Functions.DIGIT_SUM_SQUARES.z(n);
    }
    return false;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return mPrevious;
    }
    if (mN == 1) {
      // The least preimage of a cycle member can itself be on the cycle.
      // Check this boundary case with the first-hit definition directly.
      for (Z k = Z.ONE; ; k = k.add(1)) {
        if (atDistance(k, 1)) {
          mPrevious = k;
          return k;
        }
      }
    }
    Word best = leastPreimage(mPrevious);
    // Every contender has at most best.length digits, hence its first
    // image is at most 81 times that length.
    for (Z k = Z.ONE; k.compareTo(best.mLength.multiply(81)) <= 0; k = k.add(1)) {
      if (atDistance(k, mN - 1)) {
        final Word preimage = leastPreimage(k);
        if (preimage.compareTo(best) < 0) {
          best = preimage;
        }
      }
    }
    mPrevious = best.value();
    return mPrevious;
  }
}
