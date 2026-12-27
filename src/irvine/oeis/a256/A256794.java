package irvine.oeis.a256;

import irvine.oeis.DifferenceSequence;

/**
 * A256794 First differences of A256792.
 * @author Gregory Morse
 */
public class A256794 extends DifferenceSequence {

  /** Construct the sequence. */
  public A256794() {
    super(1, new A256792());
  }
}
