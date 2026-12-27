package irvine.oeis.a005;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A005847 Imaginary quadratic fields with class number 2 (a finite sequence).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A005847 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param h target class number
   */
  protected A005847(final int h) {
    super(1, FINITE, new Z[0]);
    // Watkins: absolute fundamental discriminant at most 13843 for h <= 10.
    for (long d = 1; d <= 13843; ++d) {
      final long disc = (d & 3) == 3 ? -d : -4 * d;
      if (disc >= -13843 && Functions.MOBIUS.i(d) != 0 && LongUtils.classNumber(disc) == h) {
        add(Z.valueOf(d));
      }
    }
  }

  /** Construct the sequence. */
  public A005847() {
    this(2);
  }
}
