package irvine.oeis.a085;

import irvine.oeis.recur.LinearRecurrence;

/**
 * A085640 Resultant of the polynomial x^3-1 and the Chebyshev polynomial of the first kind T_n(x).
 * @author Sean A. Irvine
 */
public class A085640 extends LinearRecurrence {

  /** Construct the sequence. */
  public A085640() {
    // T_n(1) = 1, leaving the product at conjugate primitive cube roots.
    super(1, new long[] {-1, 4, 6, 4}, new long[] {1, 7, 37, 193});
  }
}
