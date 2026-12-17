package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A261511 Twin primes with both terms having distinct digits in descending order.
 * @author Georg Fischer
 */
public class A261511 extends MonotoneDigitSequence {

  private static boolean isTwin(final Z n) {
    return n.isProbablePrime() && ordered(n, 10, false);
  }

  /** Construct the sequence. */
  public A261511() {
    super(1, false, n -> n.isProbablePrime() && (isTwin(n.add(2)) || isTwin(n.subtract(2))), Selection.ALL);
  }
}
