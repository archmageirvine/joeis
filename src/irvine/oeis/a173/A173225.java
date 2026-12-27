package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A173225 a(n) is the smallest nonnegative m such that average digit of m^2 is n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A173225 extends FiniteSequence {

  /** Construct the sequence. */
  public A173225() {
    super(0, FINITE, new Z[0]);
    for (int d = 0; d < 10; ++d) {
      int m = 0;
      while (Functions.DIGIT_SUM.i(m * m) != d * Functions.DIGIT_LENGTH.i(m * m)) {
        ++m;
      }
      add(Z.valueOf(m));
    }
  }
}
