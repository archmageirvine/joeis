package irvine.oeis.a134;

import irvine.oeis.FilterSequence;

/**
 * A134766 Primes among variant of permutational numbers A134750.
 * @author Gregory Morse
 */
public class A134766 extends FilterSequence {

  /** Construct the sequence. */
  public A134766() {
    super(1, new A134750(), n -> n.isProbablePrime());
  }
}
