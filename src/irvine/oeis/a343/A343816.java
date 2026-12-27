package irvine.oeis.a343;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A343816 a(n) is the least start of exactly n consecutive odd numbers that are cyclic numbers (A003277).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A343816 extends FiniteSequence {

  /** Construct the sequence. */
  public A343816() {
    super(1, FINITE, new int[0]);
    // Nine consecutive odd numbers include a multiple of 9.
    final long[] first = new long[8];
    int missing = first.length;
    int len = 0;
    for (long k = 1; missing != 0; k += 2) {
      if (Predicates.CYCLIC.is(k)) {
        ++len;
      } else if (len != 0) {
        if (first[len - 1] == 0) {
          first[len - 1] = k - 2L * len;
          --missing;
        }
        len = 0;
      }
    }
    for (final long k : first) {
      add(Z.valueOf(k));
    }
  }
}
