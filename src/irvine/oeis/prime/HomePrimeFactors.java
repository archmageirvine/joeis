package irvine.oeis.prime;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Starting number followed by the successive prime factorizations in a
 * terminating home prime trajectory, including the final prime.
 * @author Gregory Morse
 */
public class HomePrimeFactors extends FiniteSequence {

  private static List<Z> trajectory(final long start) {
    final List<Z> terms = new ArrayList<>();
    Z n = Z.valueOf(start);
    terms.add(n);
    while (true) {
      final FactorSequence fs = Jaguar.factor(n);
      final StringBuilder next = new StringBuilder();
      for (final Z p : fs.toZArray()) {
        for (int k = 0; k < fs.getExponent(p); ++k) {
          terms.add(p);
          next.append(p);
        }
      }
      if (fs.bigOmega() == 1) {
        return terms;
      }
      n = new Z(next);
    }
  }

  /**
   * Construct the factor sequence for a known terminating trajectory.
   * @param offset first index
   * @param start starting composite
   */
  public HomePrimeFactors(final int offset, final long start) {
    super(offset, FINITE, trajectory(start));
  }
}
