package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Sequences defined by the hyperoperations, starting with successor at rank zero.
 * @author Gregory Morse
 */
public abstract class HyperoperationSequence extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param formula sequence formula
   */
  protected HyperoperationSequence(final int offset, final Function<Long, Z> formula) {
    super(offset, formula);
  }

  /**
   * Compute the hyperoperation of the given rank on nonnegative integers.
   * @param rank operation rank
   * @param a left operand
   * @param b right operand
   * @return H(rank, a, b)
   */
  protected static Z hyper(final long rank, final long a, final long b) {
    if (rank == 0) {
      return Z.valueOf(b).add(1);
    }
    if (rank == 1) {
      return Z.valueOf(a).add(b);
    }
    if (rank == 2) {
      return Z.valueOf(a).multiply(b);
    }
    if (rank == 3) {
      return Z.valueOf(a).pow(b);
    }
    if (a == 0) {
      return (b & 1) == 0 ? Z.ONE : Z.ZERO;
    }
    if (b == 0 || a == 1) {
      return Z.ONE;
    }
    Z t = Z.valueOf(a);
    for (long k = 1; k < b; ++k) {
      t = hyper(rank - 1, a, t.longValueExact());
    }
    return t;
  }
}
