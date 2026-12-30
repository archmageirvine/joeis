package irvine.oeis.a257;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a256.A256914;

/**
 * A257046 Numbers having trace 1 in their enhanced squares representation, see A256913.
 * @author Gregory Morse
 */
public class A257046 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257046() {
    super(1, 0, new A256914(), 1);
  }
}
