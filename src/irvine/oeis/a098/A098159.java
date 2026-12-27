package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A098159 Numbers n with property that when writing down all the nonnegative numbers from 0 to n one uses n odd digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A098159 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param balanced require equally many odd and even digits
   */
  protected A098159(final boolean balanced) {
    super(1, FINITE, new Z[0]);
    // For n >= 100, the tens and hundreds together contribute at least
    // 10 more odd than even digits per prefix (period 200), higher places
    // contribute nonnegatively and units lose at most one. There are at
    // least 2n - 7 digits, so more than n are odd.
    int odd = 0;
    int even = 1; // initial zero
    for (int n = 1; n < 100; ++n) {
      for (int k = n; k != 0; k /= 10) {
        if ((k & 1) == 1) {
          ++odd;
        } else {
          ++even;
        }
      }
      if (odd == (balanced ? even : n)) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A098159() {
    this(false);
  }
}
