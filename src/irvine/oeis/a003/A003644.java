package irvine.oeis.a003;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A003644 Discriminants of the known imaginary quadratic fields with 1 class per genus (a finite sequence).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A003644 extends FiniteSequence {

  private static boolean fundamental(final long d) {
    return (d & 3) == 3 ? Functions.MOBIUS.i(d) != 0
      : ((d & 15) == 4 || (d & 15) == 8) && Functions.MOBIUS.i(d / 4) != 0;
  }

  /** Construct the sequence. */
  public A003644() {
    super(1, FINITE, new int[0]);
    // Enumerate the 65 known fields, without assuming completeness.
    // For a fundamental discriminant -d there are 2^(omega(d)-1) genera.
    for (long d = 3; size() < 65; ++d) {
      if (fundamental(d) && LongUtils.classNumber(-d) == (1L << (Functions.OMEGA.i(d) - 1))) {
        add(Z.valueOf(d));
      }
    }
  }
}
