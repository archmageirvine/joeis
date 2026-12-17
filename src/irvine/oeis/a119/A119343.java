package irvine.oeis.a119;

import irvine.oeis.a002.A002194;
import irvine.oeis.prime.PrimePrefixSequence;

/**
 * A119343 Theodorus primes: primes formed from the concatenation of the initial decimal digits of Theodorus's constant, sqrt(3).
 * @author Georg Fischer
 */
public class A119343 extends PrimePrefixSequence {

  /** Construct the sequence. */
  public A119343() {
    super(new A002194(), 6);
  }
}
