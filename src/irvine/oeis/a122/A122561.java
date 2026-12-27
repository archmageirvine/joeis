package irvine.oeis.a122;

import irvine.oeis.FiniteSequence;

/**
 * A122561 Position of letters from the sentence: 'aleph is one' in alphabet.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A122561 extends FiniteSequence {

  /** Construct the sequence. */
  public A122561() {
    super(1, FINITE, "alephisone".chars().map(c -> c - 'a' + 1).toArray());
  }
}
