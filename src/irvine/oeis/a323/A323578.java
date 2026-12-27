package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.base.DigitSetRows;
import irvine.oeis.base.DistinctDigitSequence;

/**
 * A323578 Primes with distinct digits for which parity of digits alternates.
 * @author Gregory Morse
 */
public class A323578 extends DistinctDigitSequence {

  /** Construct the sequence. */
  public A323578() {
    super("0123456789", n -> DigitSetRows.alternatingParity(n) && Z.valueOf(n).isPrime());
  }
}
