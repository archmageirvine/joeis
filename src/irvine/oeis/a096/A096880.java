package irvine.oeis.a096;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterSequence;

/**
 * A096880 Primes arising in A096879 (as absolute first differences).
 * @author Gregory Morse
 */
public class A096880 extends FilterSequence {

  /** Construct the sequence. */
  public A096880() {
    super(1, new DifferenceSequence(1, new A096879(), true), PRIME);
  }
}
