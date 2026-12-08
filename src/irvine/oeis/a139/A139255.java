package irvine.oeis.a139;

import irvine.oeis.ComplementSequence;

/**
 * A139255 Complement of toothpick sequence A139250.
 * @author Gregory Morse
 */
public class A139255 extends ComplementSequence {

  /** Construct the sequence. */
  public A139255() {
    super(new A139250());
  }
}
