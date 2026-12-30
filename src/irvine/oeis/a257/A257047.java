package irvine.oeis.a257;

import irvine.oeis.ComplementSequence;

/**
 * A257047 Numbers not having trace 1 in their enhanced squares representation, see A256913.
 * @author Gregory Morse
 */
public class A257047 extends ComplementSequence {

  /** Construct the sequence. */
  public A257047() {
    super(1, new A257046());
  }
}
