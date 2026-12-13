package irvine.oeis.a352;

import irvine.oeis.PrimePowerMergeSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a006.A006450;

/**
 * A352519 Numbers of the form prime(p)^q where p and q are primes. Prime powers whose prime index and exponent are both prime.
 * @author Gregory Morse
 */
public class A352519 extends PrimePowerMergeSequence {

  /** Construct the sequence. */
  public A352519() {
    super(new A006450(), new A000040());
  }
}
