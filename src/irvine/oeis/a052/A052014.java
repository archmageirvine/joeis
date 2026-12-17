package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A052014 Primes with distinct digits in descending order.
 * @author Georg Fischer
 */
public class A052014 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A052014() {
    super(1, false, Z::isProbablePrime, Selection.ALL);
  }
}
