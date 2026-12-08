package irvine.oeis.a354;

import irvine.oeis.FilterSequence;

/**
 * A354162 Products of exactly two distinct odd primes in A090252, in order of appearance.
 * @author Gregory Morse
 */
public class A354162 extends FilterSequence {

  /** Construct the sequence. */
  public A354162() {
    super(1, new A354160(), ODD);
  }
}
