package irvine.oeis.a339;

import irvine.oeis.FilterSequence;

/**
 * A339988 Prime numbers that are the sum of an odd square s and an even square t such that 0 &lt; s &lt; t.
 * @author Gregory Morse
 */
public class A339988 extends FilterSequence {

  /** Construct the sequence. */
  public A339988() {
    super(1, new A339955(), PRIME);
  }
}
