package irvine.oeis.a256;

import irvine.oeis.DifferenceSequence;

/**
 * A256399 First differences of A256219.
 * @author Gregory Morse
 */
public class A256399 extends DifferenceSequence {

  /** Construct the sequence. */
  public A256399() {
    super(1, new A256219());
  }
}
