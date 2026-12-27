package irvine.oeis.a067;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A067813 Start of a record-breaking run of consecutive integers with a number of prime factors (counted with multiplicity) equal to 3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A067813 extends FiniteSequence {

  /** Construct the sequence. */
  public A067813() {
    super(1, FINITE, new Z[0]);
    // No multiple of 8 beyond 8 can occur, so seven is the maximum.
    int best = 0;
    int run = 0;
    for (int k = 8; best < 7; ++k) {
      if (Functions.BIG_OMEGA.i(k) == 3) {
        ++run;
      } else {
        if (run > best) {
          best = run;
          add(Z.valueOf(k - run));
        }
        run = 0;
      }
    }
  }
}
