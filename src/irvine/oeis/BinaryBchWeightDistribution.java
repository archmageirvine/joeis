package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;

/**
 * Weight distributions of binary primitive narrow-sense BCH codes,
 * optionally with the parity coordinate appended.
 * @author Gregory Morse
 */
public class BinaryBchWeightDistribution extends Sequence0 {

  private static final class Spectrum {
    private final int mLength;
    private final int[] mPowers;
    private final int[] mLog;
    private final List<int[]> mCosets = new ArrayList<>();
    private final int[] mCosetOf;
    private final boolean[] mZeros;

    private Spectrum(final int length, final int dimension) {
      mLength = length;
      mPowers = new int[length];
      mLog = new int[length + 1];
      makeField();
      mCosetOf = new int[length];
      Arrays.fill(mCosetOf, -1);
      for (int j = 0; j < length; ++j) {
        if (mCosetOf[j] == -1) {
          int size = 0;
          int p = j;
          do {
            mCosetOf[p] = mCosets.size();
            p = 2 * p % length;
            ++size;
          } while (p != j);
          final int[] coset = new int[size];
          for (int k = 0; k < size; ++k) {
            coset[k] = p;
            p = 2 * p % length;
          }
          mCosets.add(coset);
        }
      }
      mZeros = new boolean[mCosets.size()];
      int rank = 0;
      for (int j = 1; rank < length - dimension && j < length; ++j) {
        final int coset = mCosetOf[j];
        if (!mZeros[coset]) {
          mZeros[coset] = true;
          rank += mCosets.get(coset).length;
        }
      }
      if (rank != length - dimension) {
        throw new IllegalArgumentException("Dimension is not a narrow-sense BCH dimension");
      }
    }

    private void makeField() {
      final int top = mLength + 1;
      for (int poly = top + 1; poly < 2 * top; poly += 2) {
        int x = 1;
        int j = 0;
        do {
          mPowers[j] = x;
          mLog[x] = j;
          ++j;
          x <<= 1;
          if ((x & top) != 0) {
            x ^= poly;
          }
        } while (x != 1 && x != 0 && j < mLength);
        // All nonzero residues are powers of x, so this is a field.
        if (j == mLength && x == 1) {
          return;
        }
      }
      throw new IllegalStateException("No primitive polynomial");
    }

    private int multiply(final int a, final int b) {
      return a == 0 || b == 0 ? 0 : mPowers[(mLog[a] + mLog[b]) % mLength];
    }

    private Z minimalPolynomial(final int[] coset) {
      final int[] p = new int[coset.length + 1];
      p[0] = 1;
      int size = 1;
      for (final int e : coset) {
        final int a = mPowers[e];
        for (int j = size; j > 0; --j) {
          p[j] = p[j - 1] ^ multiply(p[j], a);
        }
        p[0] = multiply(p[0], a);
        ++size;
      }
      Z polynomial = Z.ZERO;
      for (int j = 0; j < p.length; ++j) {
        if (p[j] == 1) {
          polynomial = polynomial.setBit(j);
        } else if (p[j] != 0) {
          throw new IllegalStateException("Minimal polynomial is not binary");
        }
      }
      return polynomial;
    }

    private Z[] weights(final int dimension) {
      final boolean dual = dimension > mLength - dimension;
      final int rank = dual ? mLength - dimension : dimension;
      final Z period = Z.ONE.setBit(mLength);
      final BinaryCodeOrbitCensus census = new BinaryCodeOrbitCensus(mLength, rank, !dual);
      // The zero exponent supplies the all-ones vector in the original
      // code. It can be counted separately by complementing each word.
      for (int j = 1; j < mCosets.size(); ++j) {
        final int[] coset = mCosets.get(j);
        if (dual ? mZeros[mCosetOf[mLength - coset[0]]] : !mZeros[j]) {
          final Z[] division = BinaryPolynomial.divideAndRemainder(period, minimalPolynomial(coset));
          if (!division[1].isZero()) {
            throw new IllegalStateException("Invalid cyclic constituent");
          }
          census.add(division[0], coset.length);
        }
      }
      final Z[] sizes = census.weights();
      return dual ? macWilliams(sizes, rank) : sizes;
    }
  }

  private static Z[] macWilliams(final Z[] weights, final int rank) {
    final int n = weights.length - 1;
    final Z[] result = new Z[weights.length];
    Arrays.fill(result, Z.ZERO);
    for (int w = 0; w <= n; ++w) {
      if (!weights[w].isZero()) {
        Z previous = Z.ZERO;
        Z current = Z.ONE;
        for (int j = 0; j <= n; ++j) {
          result[j] = result[j].add(current.multiply(weights[w]));
          final Z next = current.multiply(n - 2L * w).subtract(previous.multiply(n - j + 1L)).divide(j + 1L);
          previous = current;
          current = next;
        }
      }
    }
    for (int w = 0; w <= n; ++w) {
      result[w] = result[w].shiftRight(rank);
    }
    return result;
  }

  private final int mLength;
  private final int mDimension;
  private final boolean mExtended;
  private final int mStep;
  private Z[] mWeights;
  private int mN = -1;

  /**
   * Construct the distribution for a code of up to 256 coordinates.
   * @param length length including the parity coordinate if present
   * @param dimension dimension of the code
   */
  public BinaryBchWeightDistribution(final int length, final int dimension) {
    this(length, dimension, 1);
  }

  /**
   * Construct the distribution indexed by weight divided by a fixed step.
   * @param length length including the parity coordinate if present
   * @param dimension dimension of the code
   * @param step divisor of every occurring weight
   */
  public BinaryBchWeightDistribution(final int length, final int dimension, final int step) {
    final boolean extended = (length & (length - 1)) == 0;
    final int primitive = extended ? length - 1 : length;
    if (primitive < 3 || primitive > 255 || (primitive & (primitive + 1)) != 0 || dimension < 1 || dimension > primitive
        || step < 1 || length % step != 0) {
      throw new IllegalArgumentException("Expected a binary primitive BCH code");
    }
    mLength = length;
    mDimension = dimension;
    mExtended = extended;
    mStep = step;
  }

  @Override
  public Z next() {
    if (++mN > mLength / mStep) {
      return null;
    }
    if (mWeights == null) {
      final int primitive = mExtended ? mLength - 1 : mLength;
      final Z[] weights = new Spectrum(primitive, mDimension).weights(mDimension);
      if (mExtended) {
        mWeights = new Z[mLength + 1];
        Arrays.fill(mWeights, Z.ZERO);
        for (int j = 0; j < weights.length; ++j) {
          final int w = j + (j & 1);
          mWeights[w] = mWeights[w].add(weights[j]);
        }
      } else {
        mWeights = weights;
      }
      for (int j = 0; j < mWeights.length; ++j) {
        if (j % mStep != 0 && !mWeights[j].isZero()) {
          throw new IllegalStateException("Nonzero weight outside the indexed stride");
        }
      }
    }
    return mWeights[mN * mStep];
  }
}
