package irvine.oeis;

import java.util.ArrayList;

/**
 * Counts distinct short autocorrelations by excluding lattice points in two free digits.
 * Once the outer digits are fixed, equality of two positive-lag correlations
 * gives a linear or bilinear equation in the two free digits.
 * @author Gregory Morse
 */
final class DistinctAutocorrelationGrid {

  private final int mLength;
  private final int mMin;
  private final int mMax;
  private final int mSize;
  private final int mP;
  private final int mQ;
  private final int[] mOrder;
  private final int[] mWord;
  private final int[] mConst;
  private final int[] mX;
  private final int[] mY;
  private final int[][] mResidues;
  private final int[][] mPeriods;
  private final ArrayList<ArrayList<Integer>> mDivisors;
  private final int[] mSeen;
  private final long[] mOuter;
  private final long[] mExcluded;
  private int mEpoch;
  private int mWeight;
  private int mLevel;

  private DistinctAutocorrelationGrid(final int length, final int min, final int size) {
    mLength = length;
    mMin = min;
    mSize = size;
    mMax = min + size - 1;
    mP = (length - 2) / 2;
    mQ = length - 1 - mP;
    mWord = new int[length];
    mConst = new int[length];
    mX = new int[length];
    mY = new int[length];
    mOrder = new int[length - 2];
    int used = 0;
    for (int k = 0; k < length; ++k) {
      final int p = (k & 1) == 0 ? k / 2 : length - 1 - k / 2;
      if (p != mP && p != mQ) {
        mOrder[used++] = p;
      }
    }
    final int slope = 2 * mMax;
    mResidues = new int[2 * slope + 1][2 * slope + 1];
    mPeriods = new int[2 * slope + 1][2 * slope + 1];
    for (int b = -slope; b <= slope; ++b) {
      for (int c = -slope; c <= slope; ++c) {
        if (b != 0 && c != 0) {
          final int g = gcd(b, c);
          final int period = Math.abs(c) / g;
          mPeriods[b + slope][c + slope] = period;
          int inverse = 0;
          while (Math.floorMod(b / g * inverse - 1, period) != 0) {
            ++inverse;
          }
          mResidues[b + slope][c + slope] = inverse;
        }
      }
    }
    final int maxProduct = (length + 4) * mMax * mMax;
    mDivisors = new ArrayList<>(maxProduct + 1);
    for (int i = 0; i <= maxProduct; ++i) {
      mDivisors.add(new ArrayList<>());
    }
    for (int f = 1; f <= 3 * mMax; ++f) {
      for (int i = f; i <= maxProduct; i += f) {
        mDivisors.get(i).add(f);
      }
    }
    mSeen = new int[size * size];
    mOuter = new long[size + 1];
    mExcluded = new long[size + 1];
  }

  private static int gcd(final int a, final int b) {
    int x = Math.abs(a);
    int y = Math.abs(b);
    while (y != 0) {
      final int r = x % y;
      x = y;
      y = r;
    }
    return x;
  }

  static long[] count(final int length, final int min, final int size) {
    if (length < 4 || length > 7 || min < 0 || min > 1 || size < 1 || size > 64) {
      throw new IllegalArgumentException();
    }
    final DistinctAutocorrelationGrid grid = new DistinctAutocorrelationGrid(length, min, size);
    grid.search(0, true, 0);
    long outer = 0;
    long excluded = 0;
    for (int k = 1; k <= size; ++k) {
      outer += grid.mOuter[k];
      excluded += grid.mExcluded[k];
      grid.mOuter[k] = (long) k * k * outer - excluded;
    }
    return grid.mOuter;
  }

  private void update(final int at, final int p, final int digit) {
    for (int j = 0; j < at; ++j) {
      final int q = mOrder[j];
      mConst[Math.abs(p - q)] += digit * mWord[q];
    }
    mX[Math.abs(p - mP)] += digit;
    mY[Math.abs(p - mQ)] += digit;
  }

  private void search(final int at, final boolean symmetric, final int level) {
    if (at == mOrder.length) {
      finish(symmetric ? 1 : 2, level);
      return;
    }
    final int p = mOrder[at];
    // Outside digits are chosen in mirrored pairs, with a possible final middle digit.
    final boolean right = (at & 1) != 0;
    final int lower = symmetric && right ? mWord[mOrder[at - 1]] : mMin;
    for (int digit = lower; digit <= mMax; ++digit) {
      mWord[p] = digit;
      update(at, p, digit);
      if (at != 3 || mConst[mLength - 1] != mConst[mLength - 2]) {
        search(at + 1, symmetric && (!right || digit == lower), Math.max(level, digit - mMin + 1));
      }
      update(at, p, -digit);
    }
  }

  private void exclude(final int x, final int y) {
    if (x >= mMin && x <= mMax && y >= mMin && y <= mMax) {
      final int p = x - mMin;
      final int q = y - mMin;
      final int k = p * mSize + q;
      if (mSeen[k] != mEpoch) {
        mSeen[k] = mEpoch;
        mExcluded[Math.max(mLevel, Math.max(p, q) + 1)] += mWeight;
      }
    }
  }

  private void vertical(final int x) {
    if (x >= mMin && x <= mMax) {
      for (int y = mMin; y <= mMax; ++y) {
        exclude(x, y);
      }
    }
  }

  private void horizontal(final int y) {
    if (y >= mMin && y <= mMax) {
      for (int x = mMin; x <= mMax; ++x) {
        exclude(x, y);
      }
    }
  }

  private void linear(final int b, final int c, final int d) {
    if (c == 0) {
      if (b != 0 && d % b == 0) {
        vertical(d / b);
      }
    } else if (b == 0) {
      if (d % c == 0) {
        horizontal(d / c);
      }
    } else {
      final int s = 2 * mMax;
      final int period = mPeriods[b + s][c + s];
      final int g = Math.abs(c) / period;
      if (d % g == 0) {
        final int first = Math.floorMod(mResidues[b + s][c + s] * (d / g) - mMin, period);
        for (int x = mMin + first; x <= mMax; x += period) {
          exclude(x, (d - b * x) / c);
        }
      }
    }
  }

  private void bilinear(final int b, final int c, final int d) {
    // xy + bx + cy = d iff (x + c)(y + b) = d + bc.
    final int product = d + b * c;
    if (product == 0) {
      vertical(-c);
      horizontal(-b);
    } else {
      final ArrayList<Integer> factors = mDivisors.get(Math.abs(product));
      for (int j = 0; j < factors.size(); ++j) {
        final int f = factors.get(j);
        final int q = product / f;
        exclude(f - c, q - b);
        exclude(-f - c, -q - b);
      }
    }
  }

  private void finish(final int weight, final int level) {
    // Lag zero is strictly larger for nonzero words by Cauchy-Schwarz
    // on zero-padded shifts. The zero word already repeats positive lags.
    final int mixed = mQ - mP;
    for (int i = 1; i < mLength; ++i) {
      if (i != mixed) {
        for (int j = i + 1; j < mLength; ++j) {
          if (j != mixed && mConst[i] == mConst[j] && mX[i] == mX[j] && mY[i] == mY[j]) {
            return;
          }
        }
      }
    }
    ++mEpoch;
    mWeight = weight;
    mLevel = level;
    mOuter[level] += weight;
    for (int i = 1; i < mLength; ++i) {
      if (i != mixed) {
        bilinear(mX[mixed] - mX[i], mY[mixed] - mY[i], mConst[i] - mConst[mixed]);
        for (int j = i + 1; j < mLength; ++j) {
          if (j != mixed) {
            linear(mX[i] - mX[j], mY[i] - mY[j], mConst[j] - mConst[i]);
          }
        }
      }
    }
  }
}
