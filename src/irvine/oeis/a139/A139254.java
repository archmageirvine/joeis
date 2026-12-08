package irvine.oeis.a139;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a000.A000040;

/**
 * A139254 Primes that are not toothpick primes.
 * @author Gregory Morse
 */
public class A139254 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A139254() {
    super(new A000040(), new A139253());
  }
}
