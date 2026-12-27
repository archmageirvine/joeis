package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A111482 Least triangular number whose digits include a permutation of {0,1,...,n}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A111482 extends FiniteSequence {

  /** Construct the sequence. */
  public A111482() {
    super(0, FINITE, new Z[0]);
    long t = 0;
    long k = 0;
    for (int n = 0; n <= 9; ++n) {
      final int mask = (2 << n) - 1;
      while ((Functions.SYNDROME.i(t) & mask) != mask) {
        t += ++k;
      }
      add(Z.valueOf(t));
    }
  }
}
