package irvine.oeis.a249;

import java.time.Month;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A249867 Number of days between prime dates in a non-leap year; starting with Feb 2 and ending with Feb 2 in the following year.
 * @author Georg Fischer, Gregory Morse
 */
public class A249867 extends FiniteSequence {

  A249867(final boolean leap) {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    int gap = 0;
    for (final Month month : Month.values()) {
      for (int day = 1; day <= month.length(leap); ++day) {
        ++gap;
        if (prime.isPrime(month.getValue()) && prime.isPrime(day)) {
          if (month != Month.FEBRUARY || day != 2) {
            add(Z.valueOf(gap));
          }
          gap = 0;
        }
      }
    }
    add(Z.valueOf(gap + 31 + 2));
  }

  /** Construct the sequence. */
  public A249867() {
    this(false);
  }
}
