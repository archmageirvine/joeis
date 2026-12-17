package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A259028 a(n) = least number m such that digital root of m is n*(digital root of m-th prime).
 * @author Georg Fischer
 */
public class A259028 extends FiniteSequence {

  /** Construct the sequence. */
  public A259028() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 9; ++n) {
      long k = 1;
      while (Functions.DIGIT_SUM_ROOT.i(k) != n * Functions.DIGIT_SUM_ROOT.i(Functions.PRIME.z(k))) {
        ++k;
      }
      add(Z.valueOf(k));
    }
  }
}
