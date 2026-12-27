package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A092209 Smallest number k such that k, k+2, k+4, ..., k+2n are semiprimes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A092209 extends FiniteSequence {

  /** Construct the sequence. */
  public A092209() {
    super(0, FINITE, new Z[0]);
    // Nine consecutive numbers of step 2 include a multiple of 9,
    // necessarily 9 itself. A run containing 9 would include 7 or 11.
    int length = 0;
    for (int k = 4; length < 8; ++k) {
      for (int j = 0; Functions.BIG_OMEGA.i(k + 2 * j) == 2; ++j) {
        if (j == length) {
          add(Z.valueOf(k));
          ++length;
        }
      }
    }
  }
}
