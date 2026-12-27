package irvine.oeis.a129;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A129352 Number parallelogram based on Pascal's triangle, read along diagonals.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A129352 extends FiniteSequence {

  /** Construct the sequence. */
  public A129352() {
    super(0, FINITE, new Z[0]);
    for (int d = 0; d <= 8; ++d) {
      for (int k = Math.max(0, d - 4); k <= Math.min(d, 4); ++k) {
        add(Binomial.binomial(d, k).multiply(Binomial.binomial(8 - d, 4 - k)));
      }
    }
  }
}
