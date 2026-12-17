package irvine.oeis.partition;

import java.util.TreeSet;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Distinct Dynkin indices of sl(2) subalgebras of a classical Lie algebra.
 * See D. I. Panyushev, arXiv:1311.3170, Theorem 2.1.
 * @author Gregory Morse
 */
public class DynkinIndices extends FiniteSequence {

  private static boolean admissible(final int[] parts, final char type) {
    // Orthogonal: even parts occur in pairs. Symplectic: odd parts do.
    if (type != 'A') {
      final int parity = type == 'C' ? 1 : 0;
      for (int k = 0; k < parts.length; ++k) {
        if ((parts[k] & 1) == parity) {
          if (k + 1 == parts.length || parts[k] != parts[k + 1]) {
            return false;
          }
          ++k;
        }
      }
    }
    return true;
  }

  private static TreeSet<Z> indices(final char type, final int rank) {
    final int dim;
    switch (type) {
      case 'A':
        dim = rank + 1;
        break;
      case 'B':
        dim = 2 * rank + 1;
        break;
      case 'C':
      case 'D':
        dim = 2 * rank;
        break;
      default:
        throw new IllegalArgumentException();
    }
    final TreeSet<Z> res = new TreeSet<>();
    final IntegerPartition partitions = new IntegerPartition(dim);
    int[] parts;
    while ((parts = partitions.next()) != null) {
      if (admissible(parts, type)) {
        Z sum = Z.ZERO;
        for (final int part : parts) {
          sum = sum.add(Binomial.binomial(part + 1, 3));
        }
        if (!sum.isZero()) {
          res.add(type == 'B' || type == 'D' ? sum.divide2() : sum);
        }
      }
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param offset first index
   * @param type classical type A, B, C or D
   * @param rank rank of the Lie algebra
   */
  protected DynkinIndices(final int offset, final char type, final int rank) {
    super(offset, FINITE, indices(type, rank));
  }
}
