package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.SelfDualWeightDistribution;

/**
 * A120373 Weight distribution of [72,36,12] doubly-even binary self-dual extended quadratic-residue (or QR) code.
 * @author Georg Fischer
 */
public class A120373 extends SelfDualWeightDistribution {

  // Row-reduce 36 consecutive cyclic shifts of the nonzero squares over GF(2).
  private static long[] parityRows() {
    Z row = Z.ZERO;
    for (int i = 1; i <= 35; ++i) {
      row = row.setBit(i * i % 71);
    }
    final Z[] rows = new Z[36];
    for (int i = 0; i < rows.length; ++i) {
      rows[i] = row;
      row = row.shiftRight(1).or(row.testBit(0) ? Z.ONE.shiftLeft(70) : Z.ZERO);
    }
    for (int i = 0; i < rows.length; ++i) {
      int pivot = i;
      while (!rows[pivot].testBit(i)) {
        ++pivot;
      }
      final Z t = rows[i];
      rows[i] = rows[pivot];
      rows[pivot] = t;
      for (int j = 0; j < rows.length; ++j) {
        if (j != i && rows[j].testBit(i)) {
          rows[j] = rows[j].xor(rows[i]);
        }
      }
    }
    final long[] parity = new long[36];
    for (int i = 0; i < rows.length; ++i) {
      parity[i] = rows[i].shiftRight(36).longValueExact();
    }
    return parity;
  }

  private static boolean isFirst(final long info, final long parity) {
    long lo = info;
    long hi = parity;
    for (int i = 1; i < 71; ++i) {
      final long bit = lo & 1;
      lo = (lo >>> 1) | ((hi & 1) << 35);
      hi = (hi >>> 1) | (bit << 34);
      if (lo < info && Long.bitCount(lo) <= 5) {
        return false;
      }
    }
    return true;
  }

  private static long orbits(final long[] rows, final int start, final int weight, final long info, final long parity) {
    long count = weight + Long.bitCount(parity) == 11 && isFirst(info, parity) ? 1 : 0;
    if (weight < 5) {
      for (int i = start; i < rows.length; ++i) {
        count += orbits(rows, i + 1, weight + 1, info | (1L << i), parity ^ rows[i]);
      }
    }
    return count;
  }

  // Every weight-11 orbit has 71 words and a 36-bit window of weight at most floor(36*11/71).
  // By transitivity, puncturing sends 12/72 of the extended weight-12 words to weight 11.
  protected A120373(final Mode mode) {
    super(2, 72, 12, 4, mode == Mode.FULL ? 4 : 1, mode, Z.valueOf(71 * 6 * orbits(parityRows(), 0, 0, 0, 0)));
  }

  /** Construct the sequence. */
  public A120373() {
    this(Mode.FULL);
  }
}
