package irvine.oeis.a129;

import irvine.oeis.FilterSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a030.A030433;

/**
 * A129081 Primes appearing in partial sums of A030433 (primes ending in 9).
 * @author Gregory Morse
 */
public class A129081 extends FilterSequence {

  /** Construct the sequence. */
  public A129081() {
    super(1, new PartialSumSequence(1, new A030433()), PRIME);
  }
}
