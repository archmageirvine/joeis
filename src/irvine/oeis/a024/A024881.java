package irvine.oeis.a024;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A024881 Weight distribution of [ 17,8,6 ] binary quadratic-residue code.
 * @author Georg Fischer, Gregory Morse
 */
public class A024881 extends FiniteSequence {

  protected enum Code { EVEN, FULL, EXTENDED, SHORTENED }

  // For p = 17 and 41 the cyclic shifts of the nonzero squares
  // span the even subcode. The other coset consists of complements.
  protected A024881(final int p, final Code code) {
    super(0, FINITE, new Z[0]);
    long row = 0;
    for (int k = 1; k <= p / 2; ++k) {
      row |= 1L << (k * k % p);
    }
    final long[] basis = new long[p / 2];
    final long mask = (1L << p) - 1;
    for (int k = 0; k < basis.length; ++k) {
      basis[k] = row;
      row = ((row << 1) & mask) | (row >>> (p - 1));
    }
    final int[] counts = new int[p + 2];
    long word = 0;
    int max = 0;
    for (int k = 0; k < 1 << basis.length; ++k) {
      if (k != 0) {
        word ^= basis[Integer.numberOfTrailingZeros(k)];
      }
      if (code != Code.SHORTENED || (word & 1) == 0) {
        final int weight = Long.bitCount(word);
        ++counts[weight];
        max = Math.max(max, weight);
        if (code == Code.FULL || code == Code.EXTENDED) {
          final int other = p - weight + (code == Code.EXTENDED ? 1 : 0);
          ++counts[other];
          max = Math.max(max, other);
        }
      }
    }
    for (int k = 0; k <= max; k += code == Code.FULL ? 1 : 2) {
      add(Z.valueOf(counts[k]));
    }
  }

  /** Construct the sequence. */
  public A024881() {
    this(17, Code.EVEN);
  }
}
