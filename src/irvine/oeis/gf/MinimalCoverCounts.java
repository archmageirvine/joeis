package irvine.oeis.gf;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * Coefficients of the generating functions for minimal covers
 * with a fixed number of labeled sets.
 * @author Gregory Morse
 */
public final class MinimalCoverCounts {

  private final Map<Integer, DirectSequence> mRows = new HashMap<>();

  /**
   * Retrieve the coefficient at the specified deficiency.
   * @param sets number of sets
   * @param deficiency coefficient index
   * @return the coefficient
   */
  public Z coefficient(final int sets, final int deficiency) {
    return mRows.computeIfAbsent(sets, n -> DirectSequence.create(0,
      new EulerTransform(0, new LambdaSequence(1, k -> Binomial.binomial(n, k + 1)), 1)))
      .a(deficiency);
  }

  /**
   * Count balanced minimal covers.
   * @param elements size of the ground set
   * @param blocks number of blocks
   * @return the number of covers
   */
  public Z count(final int elements, final int blocks) {
    if (elements < blocks) {
      return Z.ZERO;
    }
    final int sets = 1 + (elements - 1) / blocks;
    return coefficient(sets, Math.toIntExact((long) blocks * sets - elements));
  }
}
