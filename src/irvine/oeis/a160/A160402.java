package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.base.DistinctDigitSequence;

/**
 * A160402 Primes made up of all distinct digits except 0 and 1.
 * @author Gregory Morse
 */
public class A160402 extends DistinctDigitSequence {

  /** Construct the sequence. */
  public A160402() {
    super("23456789", n -> n >= 10000000 && Z.valueOf(n).isPrime());
  }
}
