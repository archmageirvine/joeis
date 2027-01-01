package irvine.oeis.a345;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000037;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A345475 Nonsquares k whose continued fraction for the square root of k has a periodic part that is a nondecreasing sequence.
 * @author Gregory Morse
 */
public class A345475 extends FilterSequence {

  /** Construct the sequence. */
  public A345475() {
    super(1, new A000037(), v -> {
      final long[] period = SquareRootPeriod.terms(v.longValueExact()).toArray();
      for (int k = 1; k < period.length; ++k) {
        if (period[k] < period[k - 1]) {
          return false;
        }
      }
      return true;
    });
  }
}
