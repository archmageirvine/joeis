package irvine.oeis.a347;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a342.A342925;

/**
 * A347878 Numbers k for which A003415(sigma(k)) is even.
 * @author Gregory Morse
 */
public class A347878 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A347878() {
    super(1, 1, new A342925(), n -> n.isEven());
  }
}
