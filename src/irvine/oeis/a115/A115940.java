package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A115940 Pandigital (meaning every digit appears exactly once) triangular numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A115940 extends FiniteSequence {

  /** Construct the sequence. */
  public A115940() {
    super(1, FINITE, new Z[0]);
    for (long n = 1; ; ++n) {
      final long v = n * (n + 1) / 2;
      if (v >= 10000000000L) {
        break;
      }
      if (Functions.SYNDROME.i(v) == 1023) {
        add(Z.valueOf(v));
      }
    }
  }
}
