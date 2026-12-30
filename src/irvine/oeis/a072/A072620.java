package irvine.oeis.a072;

import irvine.oeis.InverseSequence;

/**
 * A072620 Permutation of natural numbers obtained from the permutation A072089 (zero-based).
 * @author Gregory Morse
 */
public class A072620 extends InverseSequence {

  /** Construct the sequence. */
  public A072620() {
    super(0, 0, new A072619(), 0);
  }
}
