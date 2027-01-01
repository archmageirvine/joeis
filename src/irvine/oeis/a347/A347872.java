package irvine.oeis.a347;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a342.A342925;

/**
 * A347872 Numbers k such that k and A003415(sigma(k)) have the same parity.
 * @author Gregory Morse
 */
public class A347872 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A347872() {
    super(1, 1, new A342925(), (k, n) -> n.testBit(0) == ((k & 1) != 0));
  }
}
