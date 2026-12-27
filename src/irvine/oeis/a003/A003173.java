package irvine.oeis.a003;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A003173 Heegner numbers: imaginary quadratic fields with unique factorization (or class number 1).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A003173 extends FiniteSequence {

  /** Construct the sequence. */
  public A003173() {
    super(1, FINITE, new int[0]);
    // The class number one theorem gives exactly nine squarefree radicands.
    for (long d = 1; size() < 9; ++d) {
      if (Functions.MOBIUS.i(d) != 0 && LongUtils.classNumber((d & 3) == 3 ? -d : -4 * d) == 1) {
        add(Z.valueOf(d));
      }
    }
  }
}
