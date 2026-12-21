package irvine.oeis.a403;

import irvine.oeis.FilterNumberSequence;

/**
 * A403412 Numbers m such that two different pairs (a, b) with tau(a) = 3 and tau(b) = m give the same ratio a/b.
 * @author Sean A. Irvine
 */
public class A403412 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A403412() {
    super(1, m -> {
      long k = 0;
      long t;
      while ((t = ++k * (k + 2)) <= m) {
        if (m % t == 0) {
          return true;
        }
      }
      return false;
    });
  }
}
