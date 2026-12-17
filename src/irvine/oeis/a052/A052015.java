package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A052015 Primes with distinct digits in ascending order.
 * @author Georg Fischer, Gregory Morse
 */
public class A052015 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A052015() {
    super(1, true, Z::isProbablePrime, Selection.ALL);
  }
}
