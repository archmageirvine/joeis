package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import irvine.math.z.Z;

/** Counts a sum of binary cyclic constituents up to shift and Frobenius orbits. */
final class BinaryCodeOrbitCensus {

  private static final class Constituent {
    private final int mBits;
    private final long[][] mWords;
    private final int mOrder;
    private final short[] mAction;

    private Constituent(final int length, final int degree, final Z generator) {
      mBits = degree;
      final int size = 1 << degree;
      final int fieldDegree = Integer.numberOfTrailingZeros(length + 1);
      mWords = new long[size][4];
      final int[] signature = new int[size];
      final int[] rotation = new int[size];
      final int[] frobenius = new int[size];
      final Z[] words = new Z[size];
      words[0] = Z.ZERO;
      for (int j = 1; j < size; ++j) {
        final int bit = Integer.numberOfTrailingZeros(j);
        words[j] = words[j & (j - 1)].xor(generator.shiftLeft(bit));
      }
      for (int j = 0; j < size; ++j) {
        final Z value = words[j];
        signature[value.intValue() & (size - 1)] = j;
        for (int k = 0; k < 4; ++k) {
          mWords[j][k] = value.shiftRight(64L * k).longValue();
        }
      }
      for (int j = 0; j < size; ++j) {
        final Z word = words[j];
        final int lo = (word.intValue() << 1) | (word.testBit(length - 1) ? 1 : 0);
        rotation[j] = signature[lo & (size - 1)];
        int doubled = 0;
        for (int k = 0; k < degree; ++k) {
          if (word.testBit(k * ((length + 1) / 2) % length)) {
            doubled |= 1 << k;
          }
        }
        frobenius[j] = signature[doubled];
      }
      int i = rotation[1];
      int order = 1;
      while (i != 1) {
        i = rotation[i];
        ++order;
      }
      mOrder = order;
      mAction = new short[length * fieldDegree * size];
      for (int j = 0; j < size; ++j) {
        int base = j;
        for (int f = 0; f < fieldDegree; ++f) {
          int word = base;
          for (int r = 0; r < length; ++r) {
            mAction[((f * length + r) << degree) | j] = (short) word;
            word = rotation[word];
          }
          base = frobenius[base];
        }
      }
    }

    private int apply(final int action, final int index) {
      return mAction[(action << mBits) | index];
    }
  }

  private final int mLength;
  private final int mRank;
  private final boolean mComplement;
  private final List<Constituent> mBlocks = new ArrayList<>();
  private final long[] mWeights;
  private final Z[] mLargeWeights;
  private final long[] mWord = new long[4];
  private final long[][] mBasis;
  private int[] mPositions;

  BinaryCodeOrbitCensus(final int length, final int rank, final boolean complement) {
    mLength = length;
    mRank = rank;
    mComplement = complement;
    mWeights = new long[length + 1];
    mLargeWeights = rank <= 62 ? null : new Z[length + 1];
    mBasis = new long[4][rank];
  }

  void add(final Z generator, final int dimension) {
    mBlocks.add(new Constituent(mLength, dimension, generator));
  }

  private void xor(final long[] word) {
    for (int j = 0; j < 4; ++j) {
      mWord[j] ^= word[j];
    }
  }

  private void addWeight(final int weight, final long count) {
    if (mLargeWeights == null) {
      mWeights[weight] += count;
    } else {
      mLargeWeights[weight] = mLargeWeights[weight].add(count);
    }
  }

  private void gray(final int start, final int end, final long multiplicity) {
    long a = mWord[0];
    long b = mWord[1];
    long c = mWord[2];
    long d = mWord[3];
    addWeight(Long.bitCount(a) + Long.bitCount(b) + Long.bitCount(c) + Long.bitCount(d), multiplicity);
    final long stop = 1L << (end - start);
    final long[] va = mBasis[0];
    final long[] vb = mBasis[1];
    final long[] vc = mBasis[2];
    final long[] vd = mBasis[3];
    if (mLength <= 64) {
      for (long j = 1; j < stop; ++j) {
        a ^= va[start + Long.numberOfTrailingZeros(j)];
        mWeights[Long.bitCount(a)] += multiplicity;
      }
    } else if (mLength <= 128) {
      for (long j = 1; j < stop; ++j) {
        final int k = start + Long.numberOfTrailingZeros(j);
        a ^= va[k];
        b ^= vb[k];
        mWeights[Long.bitCount(a) + Long.bitCount(b)] += multiplicity;
      }
    } else {
      for (long j = 1; j < stop; ++j) {
        final int k = start + Long.numberOfTrailingZeros(j);
        a ^= va[k];
        b ^= vb[k];
        c ^= vc[k];
        d ^= vd[k];
        mWeights[Long.bitCount(a) + Long.bitCount(b) + Long.bitCount(c) + Long.bitCount(d)] += multiplicity;
      }
    }
  }

  // Each component is invariant under the coordinate permutations.
  // Select one coefficient per stabilizer orbit, and account for its
  // orbit size before descending to the next component.
  private void visit(final int step, final int[] group, final int order, final long multiplicity) {
    if (order == 1 && mLargeWeights == null) {
      gray(mPositions[step], mPositions[mBlocks.size()], multiplicity);
      return;
    }
    if (step == mBlocks.size()) {
      int weight = 0;
      for (final long word : mWord) {
        weight += Long.bitCount(word);
      }
      addWeight(weight, multiplicity);
      return;
    }
    final Constituent block = mBlocks.get(step);
    final boolean[] seen = new boolean[block.mWords.length];
    final int[] stabilizer = new int[order];
    for (int k = 0; k < seen.length; ++k) {
      if (!seen[k]) {
        int fixed = 0;
        for (int j = 0; j < order; ++j) {
          final int image = block.apply(group[j], k);
          seen[image] = true;
          if (image == k) {
            stabilizer[fixed++] = group[j];
          }
        }
        xor(block.mWords[k]);
        visit(step + 1, stabilizer, fixed, multiplicity * (order / fixed));
        xor(block.mWords[k]);
      }
    }
  }

  Z[] weights() {
    mBlocks.sort(Comparator.comparingInt((Constituent b) -> b.mOrder).reversed());
    mPositions = new int[mBlocks.size() + 1];
    int bits = 0;
    for (int j = 0; j < mBlocks.size(); ++j) {
      mPositions[j] = bits;
      final Constituent block = mBlocks.get(j);
      for (int i = 0; i < block.mBits; ++i) {
        for (int k = 0; k < 4; ++k) {
          mBasis[k][bits] = block.mWords[1 << i][k];
        }
        ++bits;
      }
    }
    mPositions[mBlocks.size()] = bits;
    if (bits + (mComplement ? 1 : 0) != mRank) {
      throw new IllegalStateException("Incorrect cyclic dimension");
    }
    if (mLargeWeights != null) {
      Arrays.fill(mLargeWeights, Z.ZERO);
    }
    final int[] group = new int[mLength * Integer.numberOfTrailingZeros(mLength + 1)];
    for (int j = 0; j < group.length; ++j) {
      group[j] = j;
    }
    visit(0, group, group.length, 1);
    final Z[] weights = new Z[mLength + 1];
    Z total = Z.ZERO;
    for (int j = 0; j <= mLength; ++j) {
      weights[j] = mLargeWeights == null ? Z.valueOf(mWeights[j]) : mLargeWeights[j];
      if (mComplement) {
        weights[j] = weights[j].add(mLargeWeights == null ? Z.valueOf(mWeights[mLength - j]) : mLargeWeights[mLength - j]);
      }
      total = total.add(weights[j]);
    }
    if (!total.equals(Z.ONE.shiftLeft(mRank)) || !weights[0].equals(Z.ONE)) {
      throw new IllegalStateException("Orbit census lost codewords");
    }
    return weights;
  }
}
